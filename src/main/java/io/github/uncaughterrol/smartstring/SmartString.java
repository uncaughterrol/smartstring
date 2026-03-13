package io.github.uncaughterrol.smartstring;

public final class SmartString {

    private final String value;

    public SmartString(String value) {
        this.value = value;
    }

    public static SmartString of(String value) {
        return new SmartString(value);
    }

    public String value() {
        return value;
    }

    // --- Chainable methods (immutable) ---

    public SmartString capFirst() {
        return new SmartString(SmartStringUtils.capFirst(value));
    }

    public SmartString uncapFirst() {
        return new SmartString(SmartStringUtils.uncapFirst(value));
    }

    public SmartString toCamelCase() {
        return new SmartString(SmartStringUtils.toCamelCase(value));
    }

    public SmartString toPascalCase() {
        return new SmartString(SmartStringUtils.toPascalCase(value));
    }

    public SmartString toDotCase() {
        return new SmartString(SmartStringUtils.toDotCase(value));
    }

    public SmartString toKebabCase() {
        return new SmartString(SmartStringUtils.toKebabCase(value));
    }

    public SmartString toSnakeCase() {
        return new SmartString(SmartStringUtils.toSnakeCase(value));
    }

    public SmartString toUpperSnakeCase() {
        return new SmartString(SmartStringUtils.toUpperSnakeCase(value));
    }

    public SmartString toLowerSentenceCase() {
        return new SmartString(SmartStringUtils.toLowerSentenceCase(value));
    }

    public SmartString toSentenceCase() {
        return new SmartString(SmartStringUtils.toSentenceCase(value));
    }

    public SmartString toPlural() {
        return new SmartString(SmartStringUtils.toPlural(value));
    }

    public SmartString toSingular() {
        return new SmartString(SmartStringUtils.toSingular(value));
    }

    @Override
    public String toString() {
        return value;
    }
}