package reflectiveService;

import reflectiveService.annotations.RequiresMethod;
import reflectiveService.annotations.RequiresMethods;

import java.lang.invoke.MethodType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;

public class MethodService {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(MethodService.class);

    /// Checks if the given class has all methods specified in the @RequiresMethods annotation
    /// of the calling test case. The strictness level defined in the annotation controls
    /// how many required methods may be missing before the check fails.
    ///
    /// @param clazz The class to check for required methods.
    /// @return A map of method names to Method objects for all required methods found in the class.
    /// @throws AssertionError if the class is missing too many required methods or has incorrect return types.
    public Map<String, Method> getExpectedMethods(Class<?> clazz) {
        HashMap<String, Method> methods = new HashMap<>();
        Method callingTest = getCallingTestcase();
        RequiresMethod[] annotations = AnnotationService.getRequiredMethods(callingTest);
        int strictnessLevel = AnnotationService.getStrictness(callingTest).toInt();
        int misses = 0;

        for (RequiresMethod rm : annotations) {
            String methodName = rm.name();
            Class<?>[] params = rm.params();

            Optional<Method> method = findMethod(clazz, methodName, params);

            if (method.isEmpty()) {
                misses++;
                log.error("Method {} with parameters {} not found in class {}.", methodName, params, clazz.getName());
                if (misses > strictnessLevel) {
                    String errorMsg = String.format("Class %s is missing too many required methods. Allowed misses: %d, Actual misses: %d.", clazz.getName(), strictnessLevel, misses);
                    log.error(errorMsg);
                    throw new AssertionError(errorMsg);
                }
            }

            Method m = method.orElseThrow(() ->
                    new AssertionError(
                            "Method "
                                    + methodName
                                    + " with parameters "
                                    + Arrays.toString(params)
                                    + " not found in class "
                                    + clazz.getName()
                    )
            );

            if (m.getReturnType() != rm.returns()) {
                misses++;
                if (misses > strictnessLevel) {
                    log.error("Class {} incorrect return type {}, expected {} - Allowed misses: {}, Actual misses: {}.", clazz.getName(), rm.returns().getName(), m.getReturnType().getName(), strictnessLevel, misses);
                    return methods;
                }
            }

            methods.put(m.getName(), m);

        }
        return methods;
    }

    /// Retrieves the method of the calling test case that is annotated with @RequiresMethods.
    /// This method inspects the current thread's stack trace to find the appropriate method.
    ///
    /// @return The Method object of the calling test case annotated with @RequiresMethods.
    /// @throws RuntimeException if no such method is found or if a class cannot be loaded.
    static Method getCallingTestcase() {
        try {
            StackTraceElement[] stack = Thread.currentThread().getStackTrace();
            for (StackTraceElement elem : stack) {
                Class<?> cls = Class.forName(elem.getClassName());
                for (Method m : cls.getDeclaredMethods()) {
                    if (m.getName().equals(elem.getMethodName())
                            && m.isAnnotationPresent(RequiresMethods.class)) {
                        return m;
                    }
                }
            }
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        throw new RuntimeException("No calling test method found with @Requires. Error in the Test code! Do NOT call without the annotation!");
    }

    public static <T> T invokeStaticMethod(Method method, Class<T> returnType, Object... args) {
        if (!method.canAccess(null)) {
            method.setAccessible(true);
        }
        try {
            Object result = method.invoke(null, args);

            if (returnType.isPrimitive()) {
                returnType = wrap(returnType);
            }

            if (returnType.isInstance(result)) {
                return returnType.cast(result);
            } else {
                String errorMsg = String.format("Method %s has return type %s, expected %s", method.getName(), result == null ? "null" : result.getClass().getName(), returnType.getName());
                throw new AssertionError(errorMsg);
            }
        } catch (Exception e) {
            throw new RuntimeException("Could not invoke static method " + method.getName(), e);
        }
    }

    public static <T> T invokeInstanceMethod(Object instance, Method method, Class<T> returnType, Object... args) {
        if (!method.canAccess(instance)) {
            method.setAccessible(true);
        }
        try {
            Object result = method.invoke(instance, args);

            if (returnType.equals(void.class)) {
                return null;
            }

            if (returnType.isPrimitive()) {
                returnType = wrap(returnType);
            }

            if (returnType.isInstance(result)) {
                return returnType.cast(result);
            } else {
                String errorMsg = String.format("Method %s has return type %s, expected %s", method.getName(), result == null ? "null" : result.getClass().getName(), returnType.getName());
                throw new AssertionError(errorMsg);
            }
        } catch (InvocationTargetException | IllegalAccessException e) {
            String errorMsg = String.format("Method %s threw an exception: %s", method.getName(), e);
            throw new AssertionError(errorMsg);
        }
    }

    private Optional<Method> findMethod(Class<?> clazz, String name, Class<?>[] params) {
        Class<?> current = clazz;
        while (current != null) {
            try {
                return Optional.of(current.getDeclaredMethod(name, params));
            } catch (NoSuchMethodException e) {
                current = current.getSuperclass();
            }
        }
        return Optional.empty();
    }

    @SuppressWarnings("unchecked")
    public static <T> Class<T> wrap(Class<T> c) {
        return (Class<T>) MethodType.methodType(c).wrap().returnType();
    }

    @SuppressWarnings("unchecked")
    public static <T> Class<T> unwrap(Class<T> c) {
        return (Class<T>) MethodType.methodType(c).unwrap().returnType();
    }

}
