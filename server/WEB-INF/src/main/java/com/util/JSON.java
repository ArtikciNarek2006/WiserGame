package main.java.com.util;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.StringJoiner;

public final class JSON {
    private JSON() {}

    public static String stringifyArray(Object[] rows) {
        StringJoiner array = new StringJoiner(",", "[", "]");
        for (Object row : rows) {
            StringJoiner object = new StringJoiner(",", "{", "}");
            for (Field field : row.getClass().getFields()) {
                if (Modifier.isStatic(field.getModifiers())) {
                    continue;
                }
                try {
                    Object value = field.get(row);
                    object.add(quote(field.getName()) + ":" +
                            (value instanceof String ? quote((String) value) : String.valueOf(value)));
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException("Could not serialize " + field.getName(), e);
                }
            }
            array.add(object.toString());
        }
        return array.toString();
    }

    private static String quote(String value) {
        StringBuilder result = new StringBuilder("\"");
        for (int i = 0; i < value.length(); i++) {
            char character = value.charAt(i);
            if (character == '"' || character == '\\') {
                result.append('\\').append(character);
            } else if (character < 0x20) {
                result.append(String.format("\\u%04x", (int) character));
            } else {
                result.append(character);
            }
        }
        return result.append('"').toString();
    }
}
