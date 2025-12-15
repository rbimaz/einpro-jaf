package reflectiveService;

import reflectiveService.annotations.RequiresMethod;
import reflectiveService.annotations.RequiresMethods;

import java.lang.reflect.Method;

class AnnotationService {
    public static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(AnnotationService.class);

    public static RequiresMethod[] getRequiredMethods(Method caller) {
        RequiresMethods annotation = caller.getAnnotation(RequiresMethods.class);
        if (annotation == null) {
            throw new RuntimeException("No @RequiresMethods annotation found on the calling test method. Error in the Test code! Do NOT call without the annotation!");
        }
        return annotation.value();
    }

    public static Strictness getStrictness(Method caller) {
        RequiresMethods annotation = caller.getAnnotation(RequiresMethods.class);
        if (annotation == null) {
            throw new RuntimeException("No @RequiresMethods annotation found on the calling test method. Error in the Test code! Do NOT call without the annotation!");
        }
        Strictness strictness = annotation.strictness();
        if (strictness == Strictness.CASELESS) {
            strictness = Strictness.EXACT;
        }
        return strictness;
    }

}
