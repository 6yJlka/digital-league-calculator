public class Main {

    public static void main(String[] args) {
        try {
            System.out.println(Calculator.evaluate("2+3*4"));
            System.out.println(Calculator.evaluate("10/2-3"));
            System.out.println(Calculator.evaluate("2*3+4*5"));
            System.out.println(Calculator.evaluate("8/4/2"));
            System.out.println(Calculator.evaluate("7/2"));
            System.out.println(Calculator.evaluate("10/0"));
        } catch (IllegalArgumentException e){
            System.out.println("PASS: " + e.getMessage());
        }
    }
}