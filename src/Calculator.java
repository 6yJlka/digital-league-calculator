public final class Calculator {

    public static int evaluate(String expression) {
        return new Parser(expression).parseExpression();
    }

    private static class Parser {
        private final String expression;
        private int position;

        private Parser(String expression){
            this.expression = expression;
        }

        private int parseNumber(){
            int number = 0;

            while(position < expression.length()){
                char ch = expression.charAt(position);

                if(ch < '0' || ch > '9'){
                    break;
                }

                number = number * 10 + (ch - '0');
                position++;
            }
            return number;
        }

        private int parseExpression(){
            int result = parseTerm();

            while(position < expression.length()){
                char operation = expression.charAt(position);

                if(operation == '+'){
                    position++;
                    result += parseTerm();
                } else if(operation == '-'){
                    position++;
                    result -= parseTerm();
                } else {
                    break;
                }
            }
            return result;
        }

        private int parseTerm() {
            int result = parseNumber();

            while(position < expression.length()){
                char operation = expression.charAt(position);

                if(operation == '*'){
                    position++;
                    result *= parseNumber();
                } else if(operation == '/'){
                    position++;
                    int divisor = parseNumber();

                    if(divisor == 0){
                        throw new IllegalArgumentException("Division by zero");
                    }

                    result /= divisor;
                } else {
                    break;
                }
            }
            return result;
        }
    }
}