import java.util.Scanner;

// Level 1: Addition and Subtraction
class AddSub {
    void add(int a, int b) {
        System.out.println("Addition: " + (a + b));
    }
    void sub(int a, int b) {
        System.out.println("Subtraction: " + (a - b));
    }
}

// Level 2: Multiplication and Division
class MulDiv extends AddSub {
    void mul(int a, int b) {
        System.out.println("Multiplication: " + (a * b));
    }
    void div(int a, int b) {
        if (b != 0) {
            System.out.println("Division: " + (a / b));
        } else {
            System.out.println("Division by zero not allowed!");
        }
    }
}

// Level 3: Remainder
class Remainder extends MulDiv {
    void rem(int a, int b) {
        if (b != 0) {
            System.out.println("Remainder: " + (a % b));
        } else {
            System.out.println("Division by zero not allowed!");
        }
    }
}

// Main class
public class multi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        Remainder calc = new Remainder();

        calc.add(num1, num2);
        calc.sub(num1, num2);
        calc.mul(num1, num2);
        calc.div(num1, num2);
        calc.rem(num1, num2);

        sc.close();
    }
}
