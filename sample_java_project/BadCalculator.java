package examples;

public class BadCalculator {

    public static void main(String[] args) {
        int a = 10, b = 0;
        if (b != 0) {
            System.out.println("Add: " + (a + b));
            System.out.println("Sub: " + (a - b));
            System.out.println("Mul: " + (a * b));
            System.out.println("Div: " + (a / b));
        } else {
            System.out.println("Div by zero!");
        }

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 5; j++) {
                for (int k = 0; k < 3; k++) {
                    System.out.println(i + j + k);
                }
            }
        }

        String[] arr = new String[100];
        for (int i = 0; i < arr.length; i++) arr[i] = "Value " + i;
    }
}
