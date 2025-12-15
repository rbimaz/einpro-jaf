package reflectiveService.annotations;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target({})
public @interface RequiresMethod {
    String name();               // method name
    Class<?>[] params() default {}; // parameter types (empty = no args)
    Class<?> returns() default void.class; // return type (default = void)
}