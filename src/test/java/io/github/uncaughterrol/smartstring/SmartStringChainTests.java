package io.github.uncaughterrol.smartstring;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SmartStringChainTests {

    @Test
    void chain_capFirst_and_uncapFirst() {
        Assertions.assertEquals(
                "SmartString",
                SmartString.of("smartString").capFirst().value()
        );

        Assertions.assertEquals(
                "smartString",
                SmartString.of("SmartString").uncapFirst().value()
        );
    }

    @Test
    void chain_toCamelCase_and_toPascalCase() {
        Assertions.assertEquals(
                "smartStringUtils",
                SmartString.of("Smart String Utils").toCamelCase().value()
        );

        Assertions.assertEquals(
                "SmartStringUtils",
                SmartString.of("smart string utils").toPascalCase().value()
        );
    }

    @Test
    void chain_toSnakeCase_and_toUpperSnakeCase() {
        Assertions.assertEquals(
                "smart_string_utils",
                SmartString.of("SmartStringUtils").toSnakeCase().value()
        );

        Assertions.assertEquals(
                "SMART_STRING_UTILS",
                SmartString.of("SmartStringUtils").toUpperSnakeCase().value()
        );
    }

    @Test
    void chain_toKebab_and_toDotCase() {
        Assertions.assertEquals(
                "smart-string-utils",
                SmartString.of("SmartStringUtils").toKebabCase().value()
        );

        Assertions.assertEquals(
                "smart.string.utils",
                SmartString.of("SmartStringUtils").toDotCase().value()
        );
    }

    @Test
    void chain_toSentence() {
        Assertions.assertEquals(
                "Smart string utils",
                SmartString.of("SmartStringUtils").toSentenceCase().value()
        );
    }

    @Test
    void chain_toPlural_and_toSingular() {
        Assertions.assertEquals(
                "categories",
                SmartString.of("category").toPlural().value()
        );

        Assertions.assertEquals(
                "category",
                SmartString.of("categories").toSingular().value()
        );
    }

    @Test
    void chain_multipleTransformations() {
        Assertions.assertEquals(
                "ChocolateBoxes",
                SmartString.of("chocolate box")
                        .toPascalCase()
                        .toPlural()
                        .value()
        );

        Assertions.assertEquals(
                "chocolate boxes",
                SmartString.of("Chocolate Box")
                        .toSnakeCase()
                        .toLowerSentenceCase()
                        .toPlural()
                        .value()
        );
    }
}