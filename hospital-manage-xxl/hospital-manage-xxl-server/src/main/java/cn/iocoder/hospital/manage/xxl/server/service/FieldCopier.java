package cn.iocoder.hospital.manage.xxl.server.service;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

final class FieldCopier {

    private FieldCopier() {
    }

    static <T> T mapByField(Object source, T target) {
        if (source == null || target == null) {
            return target;
        }

        Map<String, Field> sourceFieldMap = toFieldMap(source.getClass());
        Class<?> current = target.getClass();
        while (current != null && current != Object.class) {
            Field[] fields = current.getDeclaredFields();
            for (Field targetField : fields) {
                Field sourceField = sourceFieldMap.get(targetField.getName());
                if (sourceField == null) {
                    continue;
                }
                try {
                    Object value = sourceField.get(source);
                    if (value == null || isAssignable(targetField.getType(), value.getClass())) {
                        targetField.setAccessible(true);
                        targetField.set(target, value);
                    }
                } catch (IllegalAccessException ignored) {
                    // 忽略单个字段复制失败，继续处理其他字段。
                }
            }
            current = current.getSuperclass();
        }
        return target;
    }

    static void setFieldValue(Object target, String fieldName, Object value) {
        Field field = findField(target.getClass(), fieldName);
        if (field == null) {
            return;
        }
        try {
            field.setAccessible(true);
            field.set(target, value);
        } catch (IllegalAccessException ignored) {
            // 忽略设置失败。
        }
    }

    static Object getFieldValue(Object target, String fieldName) {
        Field field = findField(target.getClass(), fieldName);
        if (field == null) {
            return null;
        }
        try {
            field.setAccessible(true);
            return field.get(target);
        } catch (IllegalAccessException ignored) {
            return null;
        }
    }

    private static Map<String, Field> toFieldMap(Class<?> type) {
        Map<String, Field> map = new HashMap<>();
        Class<?> current = type;
        while (current != null && current != Object.class) {
            Field[] fields = current.getDeclaredFields();
            for (Field field : fields) {
                field.setAccessible(true);
                map.putIfAbsent(field.getName(), field);
            }
            current = current.getSuperclass();
        }
        return map;
    }

    private static Field findField(Class<?> type, String name) {
        Class<?> current = type;
        while (current != null && current != Object.class) {
            try {
                return current.getDeclaredField(name);
            } catch (NoSuchFieldException ignored) {
                current = current.getSuperclass();
            }
        }
        return null;
    }

    private static boolean isAssignable(Class<?> targetType, Class<?> valueType) {
        Class<?> wrappedTarget = wrapPrimitive(targetType);
        Class<?> wrappedValue = wrapPrimitive(valueType);
        return wrappedTarget.isAssignableFrom(wrappedValue);
    }

    private static Class<?> wrapPrimitive(Class<?> type) {
        if (!type.isPrimitive()) {
            return type;
        }
        if (type == boolean.class) {
            return Boolean.class;
        }
        if (type == byte.class) {
            return Byte.class;
        }
        if (type == char.class) {
            return Character.class;
        }
        if (type == short.class) {
            return Short.class;
        }
        if (type == int.class) {
            return Integer.class;
        }
        if (type == long.class) {
            return Long.class;
        }
        if (type == float.class) {
            return Float.class;
        }
        if (type == double.class) {
            return Double.class;
        }
        return type;
    }
}