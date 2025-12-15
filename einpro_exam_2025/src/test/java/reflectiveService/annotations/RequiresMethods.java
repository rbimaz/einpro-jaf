package reflectiveService.annotations;

import reflectiveService.Strictness;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/// Annotation to specify required methods and strictness for method presence checks in tests.
/// Apply to test methods to ensure a class contains specified methods.
/// The strictness level controls how many required methods may be missing before failing.
/// If absent on a test method, a RuntimeException is thrown during method checks.
/// Strictness.CASELESS is treated as Strictness.EXACT.
/// - value: Array of required method descriptors.
/// - strictness: Level of strictness for method presence. Default is Strictness.EXACT.
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface RequiresMethods {
    RequiresMethod[] value();  // array of required methods
    Strictness strictness() default Strictness.EXACT;
}
