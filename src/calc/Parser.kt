package calc

class Parser {
    fun tokenize(input: String): List<Token> {
        val result = mutableListOf<Token>()
        var i = 0
        while (i < input.length) {
            val char = input[i]
            when {
                char.isWhitespace() -> i++
                char.isDigit() || char == '.' -> {
                    val number = buildString {
                        while (i < input.length && (input[i].isDigit() || input[i] == '.')) {
                            append(input[i++])
                        }
                    }
                    result.add(Token.Number(number.toDouble()))
                }
                char in "+*/^" -> {
                    result.add(Token.Operator(char.toString()))
                    i++
                }
                char in "()" -> {
                    result.add(Token.Parenthesis(char == '('))
                    i++
                }
                char == '-' -> {
                    val operator = result.lastOrNull()?.let{
                        if ((it is Token.Parenthesis && it.isOpen) || it is Token.Operator) "~"
                        else "-"
                    } ?: "~"
                    result.add(Token.Operator(operator))
                    i++
                }
                else -> throw IllegalArgumentException("Неожиданный символ: $char")
            }
        }
        return result
    }
}