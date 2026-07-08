import java.util.Scanner;

public class Numbers {
    public static void main(String[] args) {
        Scanner myObject = new Scanner(System.in);

        try {
            // Show choice menu
             System.out.println("Choose the type of number to enter:");
             System.out.println("1. Integer");
             System.out.println("2. Float");
             System.out.println("3. Double");

             int choice = myObject.nextInt();

             switch (choice) {
                 case 1: // Check integer
                     System.out.println("Enter an integer: ");
                     int myInt = myObject.nextInt();
                     System.out.println("You entered an integer: " + myInt);
                     if (myInt > 0) {
                         System.out.println(myInt + " is a positive integer.");
                     } else if (myInt < 0) {
                         System.out.println(myInt + " is a negative integer.");
                     } else {
                         System.out.println("The integer is Zero.");
                     }
                     break;

                 case 2: // Check float
                     System.out.println("Enter a float: ");
                     float myFloat = myObject.nextFloat();
                     System.out.println("You entered a float: " + myFloat);

                     if (myFloat > 0) {
                         System.out.println(myFloat + " is a positive number.");
                     } else if (myFloat < 0) {
                         System.out.println(myFloat + " is a negative number.");
                     } else {
                         System.out.println("The number is Zero.");
                     }
                     break;

                 case 3:
                     System.out.println("Enter a double: ");
                     double myDouble = myObject.nextDouble();
                     System.out.println("You entered a double: " + myDouble);

                     if (myDouble > 0) {
                         System.out.println(myDouble + " is a positive number.");
                     } else if (myDouble < 0) {
                         System.out.println(myDouble + " is a negative number.");
                     } else {
                         System.out.println("The number is Zero.");
                     }
                     break;
                 default:
                     System.out.println("Invalid choice. Please run again.");
             }

        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            myObject.close(); // Always close scanner
        }
    }
}
