public class Main {

    public static void main(String[] args) {
        try {
            System.out.println(Calculator.evaluate(" 2 + 2 "));
            System.out.println(Calculator.evaluate(" 2 + 3 * 4 "));
            System.out.println(Calculator.evaluate(" ( 2 + 3 ) * 4 "));
            System.out.println(Calculator.evaluate(" 123 + 45 "));
            System.out.println(Calculator.evaluate(" 10 / ( 2 + 3 ) "));
            System.out.println(Calculator.evaluate("(2+3"));
        } catch (IllegalArgumentException e){
            System.out.println("PASS: " + e.getMessage());
        }
    }
}