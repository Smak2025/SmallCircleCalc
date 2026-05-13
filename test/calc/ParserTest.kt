package calc

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class ParserTest {

    @ParameterizedTest
    @CsvSource(value = [
        "22 + 2 * (-1 + 3)",
        "0.2 + 1",
        "(2 + 6 * 3) ^ 2 / ((4 - 1) ^ 2 * (-6 + 1) ^ 3)"
    ])
    fun parseTest(input: String) {

    }
}