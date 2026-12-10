public class Main {

    public static void main(String[] args) {
        try {
            System.out.println(Calculator.evaluate("-5+3"));
            System.out.println(Calculator.evaluate("2*-3"));
            System.out.println(Calculator.evaluate("2--3"));
            System.out.println(Calculator.evaluate("-(2+3)"));
            System.out.println(Calculator.evaluate("-7/2"));
            System.out.println(Calculator.evaluate("(-2)*(-3)"));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}