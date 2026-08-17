import java.io.File;
import java.util.Scanner;
public class ReadFile {
    public static void main (String [] args) throws Exception {
        File file = new File ("notes.txt");
        Scanner reader = new Scanner(file);

        while (reader.hasNextLine()) {
            System.out.println (reader.nextLine());
        }
        reader.close();
    }
}