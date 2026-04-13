package com.letscode.alex.annotation;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class GeometryValidator {

    public Boolean validate(Object obj) throws InvocationTargetException, IllegalAccessException {
        if (obj == null) {
            return null;
        }
        Class<?> clazz = obj.getClass();

        ValidatingShape shapeAnn = clazz.getAnnotation(ValidatingShape.class);
        if (shapeAnn == null) {
            return null;
        }

        String messageTemplate = shapeAnn.value();
        String placeholder = shapeAnn.dimTemplate();
        boolean validated = false;
        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(PositiveDimension.class)) {
                validated = true;
                double val = ((Number) method.invoke(obj)).doubleValue();
                if (val <= 0) {
                    PositiveDimension dimAnn = method.getAnnotation(PositiveDimension.class);
                    String finalMessage = messageTemplate.replace(placeholder, dimAnn.value());
                    System.out.println(finalMessage);
                    return false;
                }
            }
        }
        return validated ? true : null;
    }
}
