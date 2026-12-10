public class Main {

    public static void main(String[] args) {
        try {
            System.out.println(Calculator.evaluate("123"));
            System.out.println(Calculator.evaluate("12+34"));
            System.out.println(Calculator.evaluate("5-10"));
            System.out.println(Calculator.evaluate("6*7"));
            System.out.println(Calculator.evaluate("10/2"));

            System.out.println(Calculator.evaluate("2+3*4"));
            System.out.println(Calculator.evaluate("10/2-3"));
            System.out.println(Calculator.evaluate("10-3-2"));
            System.out.println(Calculator.evaluate("8/4/2"));

            System.out.println(Calculator.evaluate("(2+3)*4"));
            System.out.println(Calculator.evaluate("2*(3+4)-5"));
            System.out.println(Calculator.evaluate("((2+3)*4)-1"));
            System.out.println(Calculator.evaluate("(((5)))"));

            System.out.println(Calculator.evaluate(" 2 + 2 "));
            System.out.println(Calculator.evaluate(" ( 2 + 3 ) * 4 "));

            System.out.println(Calculator.evaluate("-5+3"));
            System.out.println(Calculator.evaluate("2*-3"));
            System.out.println(Calculator.evaluate("2--3"));
            System.out.println(Calculator.evaluate("-(2+3)"));
            System.out.println(Calculator.evaluate("(-2)*(-3)"));

            System.out.println(Calculator.evaluate("7/2"));
            System.out.println(Calculator.evaluate("-7/2"));

        } catch (IllegalArgumentException e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }

        String[] expressions = {
                "10/0",
                "10/(2-2)",
                "2+",
                "(2+3",
                "2+a",
                "2a",
                "()",
                "2)",
                "12 34",
                "2**3",
                "2(3+4)",
                "",
                "   ",
                null
        };

        for (String expression : expressions) {
            try {
                Calculator.evaluate(expression);
                System.out.println("FAIL: " + expression);
            } catch (IllegalArgumentException e) {
                System.out.println("PASS: " + expression + " -> " + e.getMessage());
            }
        }
    }
}