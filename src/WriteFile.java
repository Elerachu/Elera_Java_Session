import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("notes.txt");
            writer.write("Hello from Java!");
            writer.close();
            System.out.println("Wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
        }
    }

}
