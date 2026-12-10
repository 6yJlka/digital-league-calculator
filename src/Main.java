public class Main {

    public static void main(String[] args) {
        String[] expressions = {
                "2+",
                "2+a",
                "2a",
                "()",
                "2)",
                "12 34",
                "",
                null,
                "10/0",
                "(2+3"
        };

        for (String expression : expressions) {
            try {
                Calculator.evaluate(expression);
                System.out.println("FAIL: " + expression);
            } catch (IllegalArgumentException e) {
                System.out.println("PASS: " + expression
                        + " -> " + e.getMessage());
            }
        }
    }
}