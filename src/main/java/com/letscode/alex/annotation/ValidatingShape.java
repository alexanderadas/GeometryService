package com.letscode.alex.annotation;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Inherited
public @interface ValidatingShape {
    String value() default "{Dim} must be positive!";
    String dimTemplate() default "{Dim}";
}
