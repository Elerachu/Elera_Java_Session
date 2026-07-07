import java.util.Scanner; // Import the Scanner class

public class palindrome {
    public static void main(String[] args){
        Scanner myObj = new Scanner(System.in); // Create a Scanner object
        System.out.println("Enter a word:");

        String word = myObj.nextLine(); // Read user input

        // Check if the word is a palindrome

        String reversed = new StringBuilder(word).reverse().toString();
        if (word.equalsIgnoreCase(reversed)) {
            System.out.println(word + " is a palindrome."); }
          else {
              System.out.println(word + " is not a palindrome");
          }

          myObj.close();
    }
}
