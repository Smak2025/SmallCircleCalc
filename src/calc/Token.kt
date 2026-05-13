package calc

sealed class Token {
    data class Number(val value: Double) : Token()
    data class Operator(val operator: String) : Token()
    data class Parenthesis(val isOpen: Boolean) : Token()
}
