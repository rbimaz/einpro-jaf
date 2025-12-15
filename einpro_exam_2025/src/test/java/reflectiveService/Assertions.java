package reflectiveService;

import java.util.Optional;


public class Assertions {

    public static void assertClassPresent(String className) {
        ClassService ECS = new ClassService();
        Optional<Class<?>> clazz = ECS.getClazz(className);
        if (clazz.isEmpty()) {
            throw new AssertionError("Class " + className + " not found.");
        }
    }

    public static void assertClassPresent(String className, String message) {
        ClassService ECS = new ClassService();
        Optional<Class<?>> clazz = ECS.getClazz(className);
        if (clazz.isEmpty()) {
            throw new AssertionError("Class " + className + " not found. " + message);
        }
    }

    public static void assertMethodsPresent(Class<?> clazz) {
        if (clazz == null) {
            throw new AssertionError("Class is null. Cannot check for methods.");
        }
        MethodService MTS = new MethodService();
        MTS.getExpectedMethods(clazz);
    }

    public static void assertMethodsPresent(Class<?> clazz, String message) {
        if (clazz == null) {
            throw new AssertionError("Class is null. Cannot check for methods. " + message);
        }
        MethodService MTS = new MethodService();
        try {
            MTS.getExpectedMethods(clazz);
        }catch (AssertionError e){
            throw new AssertionError(e.getMessage() + " " + message, e);
        }
    }

    public static void assertSubclassFrom(Class<?> subclass, Class<?> superclass) {
        if (subclass == null) {
            throw new AssertionError("Subclass is null. Cannot check inheritance.");
        }
        if (superclass == null) {
            throw new AssertionError("Superclass is null. Cannot check inheritance.");
        }
        if (!superclass.isAssignableFrom(subclass)) {
            throw new AssertionError("Class " + subclass.getName() + " does not extend or implement " + superclass.getName());
        }
    }

    public static void assertSubclassFrom(Class<?> subclass, Class<?> superclass, String message) {
        if (subclass == null) {
            throw new AssertionError("Subclass is null. Cannot check inheritance. " + message);
        }
        if (superclass == null) {
            throw new AssertionError("Superclass is null. Cannot check inheritance. " + message);
        }
        if (!superclass.isAssignableFrom(subclass)) {
            throw new AssertionError(message);
        }
    }

    public static void assertConstructorPresent(Class<?> clazz, Class<?>... params) {
        if (clazz == null) {
            throw new AssertionError("Class is null. Cannot check for constructor.");
        }
        try {
            clazz.getDeclaredConstructor(params);
        } catch (NoSuchMethodException e) {
            throw new AssertionError("Constructor with parameters " + java.util.Arrays.toString(params) +
                    " not found in class " + clazz.getName(), e);
        }
    }

    public static void assertConstructorPresent(String message, Class<?> clazz, Class<?>... params) {
        if (clazz == null) {
            throw new AssertionError("Class is null. Cannot check for constructor. " + message);
        }
        try {
            clazz.getDeclaredConstructor(params);
        } catch (NoSuchMethodException e) {
            throw new AssertionError("Constructor with parameters " + java.util.Arrays.toString(params) +
                    " not found in class " + clazz.getName() + ". " + message, e);
        }
    }

}
