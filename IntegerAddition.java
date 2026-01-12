import java.util.Scanner;

public class IntegerAddition {
    static Scanner scanner = new Scanner(System.in);
    public static void main(){

        System.out.println("Enter an integer: ");
        int num1 = scanner.nextInt();
        System.out.println("Enter a second integer: ");
        int num2 = scanner.nextInt();
        int result = add(num1, num2);
        System.out.println(result);
    }

    static int add(int a, int b) {
        return a + b;
    }
}
