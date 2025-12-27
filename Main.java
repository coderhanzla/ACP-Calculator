import java.util.Scanner;

class Addition {
    int a, b;

    void add() {
        System.out.println("Addition = " + (a + b));
    }
}

class Subtraction extends Addition {
    void subtract() {
        System.out.println("Subtraction = " + (a - b));
    }
}

class Multiplication extends Subtraction {
    void multiply() {
        System.out.println("Multiplication = " + (a * b));
    }
}

class Division extends Multiplication {
    void divide() {
        System.out.println("Division = " + (a / b));
    }
}

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Division obj = new Division();

        System.out.println("Enter two numbers:");
        obj.a = sc.nextInt();
        obj.b = sc.nextInt();

        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                obj.add();
                break;
            case 2:
                obj.subtract();
                break;
            case 3:
                obj.multiply();
                break;
            case 4:
                obj.divide();
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}
