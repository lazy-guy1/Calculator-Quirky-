import java.util.Scanner;
import java.awt.Desktop;
import java.net.URI;

boolean state = true;

void main() {
    System.out.println("Welcome to Calculator Supreme!!");
    while(state) {

        System.out.println("Press respective keys for the operations you desire!");
        System.out.println("Press 1 for Addition.");
        System.out.println("Press 2 for Subtraction.");
        System.out.println("Press 3 for Multiplication.");
        System.out.println("Press 4 for Division.");
        System.out.println("Press 5 for fun time.");
        System.out.println("Press 6 for Remainder.");
        System.out.println("Press 7 for FUN TIME!!");
        System.out.println("Press 8 for Exponent.");
        System.out.println("Press 9 for Quit.");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please select an option:");
        int choice = scanner.nextInt();
        System.out.println("Got It!!");

        System.out.println("Please input first number: (A)");
        int num1 = scanner.nextInt();
        System.out.println("Please input second number: (B)");
        int num2 = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
                break;

            case 2:
                System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
                break;

            case 3:
                System.out.println(num1 + " * " + num2 + " = " + (num1 * num2));
                break;

            case 4:
                System.out.println(num1 + " / " + num2 + " = " + (num1 / num2));
                break;

            case 5:
                try {
                    Desktop.getDesktop().browse(
                            new URI("https://www.youtube.com/watch?v=8UVNT4wvIGY")
                    );
                } catch (Exception e) {
                    e.printStackTrace();
                }

            case 6:
                System.out.println(num1 + " % " + num2 + " = " + (num1 % num2));
                break;

            case 7:
                try {
                    Desktop.getDesktop().browse(
                            new URI("https://www.youtube.com/watch?v=dQw4w9WgXcQ")
                    );
                } catch (Exception e) {
                    e.printStackTrace();
                }

            case 8:
                double d = Math.pow(num1, num2);
                int x = (int) d;
                System.out.println(num1 + " ^ " + num2 + " = " +x);
                break;

            case 9:
                System.out.println("Thanks for using Calculator!");
                state = false;
        }

        System.out.println("Do you wanna rerun Calculator");
        System.out.println("Input 1 for Yes");
        System.out.println("Input 2 for No");
        int choice2 = scanner.nextInt();
        if  (choice2 == 1) {
            System.out.println("Rerunning Calculator!");
        }else if (choice2 == 2) {
            System.out.println("Thanks for using Calculator!");
            state = false;
    }
    }
}








