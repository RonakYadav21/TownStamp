package com.townstamp.util;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class EnumStringConverter {

    // Convert Set<Enum> → Comma-separated string
    public static <E extends Enum<E>> String toString(Set<E> set) {
        if (set == null || set.isEmpty()) return "";
        return set.stream().map(Enum::name).collect(Collectors.joining(","));
    }

    // Convert comma-separated string → Set<Enum>
    public static <E extends Enum<E>> Set<E> toEnumSet(String str, Class<E> enumClass) {
        if (str == null || str.isEmpty()) return Set.of();
        return Arrays.stream(str.split(","))
                .map(value -> Enum.valueOf(enumClass, value))
                .collect(Collectors.toSet());
    }
}
