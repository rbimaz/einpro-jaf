package reflectiveService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reflectiveService.annotations.RequiresConstructor;
import reflectiveService.errors.ClassNotPresentException;

import java.io.*;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ClassService {

    private static final Logger log = LoggerFactory.getLogger(ClassService.class);
    private final Strictness strictness;

    public ClassService() {
        this.strictness = Strictness.EXACT;
    }

    public ClassService(Strictness strictness) {
        this.strictness = strictness;
    }

    public Strictness getStrictness() {
        return strictness;
    }

    public Optional<Class<?>> getClazz(String name) {
        try {
            return Optional.of(ClassService.getClassByName(name));
        } catch (ClassNotPresentException e) {
            Set<Class<?>> classes = this.getAllClasses();
            classes = classes.stream()
                    .filter(
                            c -> this.compliesWithStrictness(c.getCanonicalName(), name)
                    )
                    .collect(Collectors.toSet());
            if (classes.size() == 1) {
                log.info("Class '{}' found with strictness {}.", classes.stream().findAny().get().getCanonicalName(), this.getStrictness());
                return Optional.ofNullable(classes.iterator().next());
            } else if (classes.size() > 1) {
                log.warn("Multiple classes found matching name {} with strictness {}:", name, this.getStrictness());
                classes.forEach(c -> System.out.println(" - " + c.getCanonicalName()));
                Class<?> closest = this.getClosestMatch(name, classes);
                if (closest == null) {
                    // Invalid State
                    throw new IllegalStateException("Multiple classes found matching name " + name + " with strictness " + this.getStrictness() + ", but no closest match could be determined.");
                }
                log.warn("Selecting closest Match. {}", closest);
                return Optional.of(closest);
            }
            log.info("Class {} not found with strictness {}.", name, this.getStrictness());
            return Optional.empty();
        }
    }

    /// Attempts to load a class by its exact name.
    /// If the class is not found, a ClassNotPresentException is thrown.
    ///
    /// @param name The fully qualified name of the class to load.
    /// @return The Class object representing the loaded class.
    /// @throws ClassNotPresentException if the class cannot be found.
    private static Class<?> getClassByName(String name) throws ClassNotPresentException {
        try {
            return Class.forName(name);
        } catch (ClassNotFoundException | NoClassDefFoundError e) {
            log.info("Class {} not found by exact Match.", name);
            throw new ClassNotPresentException("Class " + name + " not found.");
        }
    }

    /// Fetches all classes available in the current classpath.
    /// This method assumes that the classes are located in a directory named "classes" next to
    /// the location of the currently executing code.
    /// It recursively scans this directory for .class files and attempts to load them.
    /// Classes that cannot be loaded are skipped with a warning.
    ///
    /// @return A set of all loaded classes.
    private Set<Class<?>> getAllClasses() {
        Set<Class<?>> classes = new HashSet<>();
        URL location = getClass().getProtectionDomain().getCodeSource().getLocation();
        Path main = null;
        try {
            main = Paths.get(location.toURI()).getParent().resolve("classes");
        } catch (URISyntaxException e) {
            log.error("Failed to resolve path to classes. Is Submission compilable?");
            log.error("Stacktrace: ", e);
            // Todo handle Invalid State
        }
        Path root = main;
        try (Stream<Path> stream = Files.walk(root)) {

            stream.filter(p -> p.toString().endsWith(".class"))
                    .forEach(
                            p -> {
                                String className = root.relativize(p)
                                        .toString()
                                        .replace(File.separatorChar, '.')
                                        .replaceAll("\\.class$", "");
                                try {
                                    classes.add(Class.forName(className));
                                } catch (ClassNotFoundException ignored) {
                                    log.warn(
                                            "Failed to load class {}. (likely) No further Action required. Skipping... ", className
                                    );
                                }
                            }
                    );
        } catch (IOException ioe) {
            log.error("Failed to load classes for path {}. Is Submission compilable?", root);
            log.error("Stacktrace: ", ioe);
            // Todo handle Invalid State
        }
        return classes;
    }


    /// Checks if the given actualName complies with the strictness level set in this instance.
    ///
    /// @param actualName The class name to check.
    /// @param targetName The target class name to compare against.
    /// @return true if the actualName complies with the strictness level, false otherwise.
    public boolean compliesWithStrictness(String actualName, String targetName) {
        switch (this.strictness) {
            case EXACT:
                return actualName.equals(targetName);
            case CASELESS:
                return actualName.equalsIgnoreCase(targetName);
            case ONE: // Fallthrough intended
            case THREE:
                int max = this.strictness.toInt();
                int distance = boundedDistance(actualName, targetName, max);
                return distance <= max;
            case NONE:
                return true;
            default:
                return false;
        }
    }

    private int boundedDistance(String a, String b, int max) {
        int[][] dp = new int[a.length() + 1][b.length() + 1];
        for (int i = 0; i <= a.length(); i++) dp[i][0] = i;
        for (int j = 0; j <= b.length(); j++) dp[0][j] = j;
        for (int i = 1; i <= a.length(); i++) {
            int minInRow = Integer.MAX_VALUE;
            for (int j = 1; j <= b.length(); j++) {
                int cost = (a.charAt(i - 1) == b.charAt(j - 1)) ? 0 : 1;
                dp[i][j] = Math.min(Math.min(dp[i - 1][j] + 1, dp[i][j - 1] + 1), dp[i - 1][j - 1] + cost);
                minInRow = Math.min(minInRow, dp[i][j]);
            }
            if (minInRow > max) return max + 1; // early exit
        }
        return dp[a.length()][b.length()];
    }

    public Class<?> getClosestMatch(String name, Set<Class<?>> classes) {
        // Filter classes that comply with strictness
        Set<Class<?>> filtered = classes.stream()
                .filter(c -> compliesWithStrictness(c.getSimpleName(), name))
                .collect(Collectors.toSet());
        if (filtered.isEmpty()) {
            return null;
        }
        // Find the class with the smallest distance
        return filtered.stream()
                .min((c1, c2) -> {
                    int d1 = boundedDistance(c1.getSimpleName(), name, Integer.MAX_VALUE);
                    int d2 = boundedDistance(c2.getSimpleName(), name, Integer.MAX_VALUE);
                    return Integer.compare(d1, d2);
                })
                .orElse(null);

    }

    public static Optional<Constructor<?>> getRequiredConstructor(Class<?> clazz) {
        Method callingTest = MethodService.getCallingTestcase();
        RequiresConstructor annotation = callingTest.getAnnotation(RequiresConstructor.class);
        if (annotation == null) {
            throw new RuntimeException("No @RequiresConstructor annotation found on the calling test method. Error in the Test code! Do NOT call without the annotation!");
        }
        Class<?>[] params = annotation.params();
        try {
            return Optional.of(clazz.getDeclaredConstructor(params));
        } catch (NoSuchMethodException e) {
            log.error("Constructor with parameters {} not found in class {}.", params, clazz.getName());
            return Optional.empty();
        }
    }

    public static <T> T createInstance(Class<T> clazz, Constructor<?> constructor, Object... initargs) {

        if (constructor == null) {
            throw new IllegalArgumentException("Constructor cannot be null");
        }

        if (!clazz.equals(constructor.getDeclaringClass())) {
            throw new IllegalArgumentException("Constructor does not belong to the specified class");
        }

        try {
            if (!constructor.canAccess(null)) {
                if (!constructor.trySetAccessible()) {
                    throw new IllegalAccessException("Could not make constructor accessible.");
                }
            }
            Object instance = constructor.newInstance(initargs);

            if (clazz.isInstance(instance)) {
                return clazz.cast(instance);
            }
            throw new ClassCastException("Constructor did not produce an instance of the expected class");
        } catch (Exception e) {
            throw new RuntimeException("Could not instantiate class " + clazz.getName() + " with provided constructor and arguments.", e);
        }
    }

}
