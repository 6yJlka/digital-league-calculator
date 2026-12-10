public final class Calculator {

    public static int evaluate(String expression) {
        if (expression == null) {
            throw new IllegalArgumentException("Expression is null");
        }

        Parser parser = new Parser(expression);
        int result = parser.parseExpression();

        if (parser.position < expression.length()) {
            throw new IllegalArgumentException("Unexpected character: " + expression.charAt(parser.position));
        }

        return result;
    }

    private static class Parser {
        private final String expression;
        private int position;

        private Parser(String expression) {
            this.expression = expression;
        }

        private int parseNumber() {
            skipWhiteSpace();

            int start = position;
            int number = 0;

            while (position < expression.length()) {
                char ch = expression.charAt(position);

                if (ch < '0' || ch > '9') {
                    break;
                }

                number = number * 10 + (ch - '0');
                position++;
            }

            if (position == start) {
                throw new IllegalArgumentException("Expected a number");
            }

            return number;
        }

        private int parseExpression() {
            int result = parseTerm();
            skipWhiteSpace();

            while (position < expression.length()) {
                char operation = expression.charAt(position);

                if (operation == '+') {
                    position++;
                    result += parseTerm();
                } else if (operation == '-') {
                    position++;
                    result -= parseTerm();
                } else {
                    break;
                }
                skipWhiteSpace();
            }
            return result;
        }

        private int parseTerm() {
            int result = parseParenthesis();
            skipWhiteSpace();

            while (position < expression.length()) {
                char operation = expression.charAt(position);

                if (operation == '*') {
                    position++;
                    result *= parseParenthesis();
                } else if (operation == '/') {
                    position++;
                    int divisor = parseParenthesis();

                    if (divisor == 0) {
                        throw new IllegalArgumentException("Division by zero");
                    }

                    result /= divisor;
                } else {
                    break;
                }
                skipWhiteSpace();
            }
            return result;
        }

        private int parseParenthesis() {
            skipWhiteSpace();
            if (position < expression.length() && expression.charAt(position) == '-') {
                position++;
                return -parseParenthesis();
            }
            if (position < expression.length() && expression.charAt(position) == '(') {
                position++;
                int result = parseExpression();
                skipWhiteSpace();

                if (position == expression.length() || expression.charAt(position) != ')') {
                    throw new IllegalArgumentException("Expected ')'");
                }

                position++;
                return result;
            }

            return parseNumber();
        }

        private void skipWhiteSpace() {
            while (position < expression.length() && Character.isWhitespace(expression.charAt(position))) {
                position++;
            }
        }
    }
}