import java.io.FileReader;
import java.io.IOException;

public class CheckedException {
    public static void main(String args[]) {
        try {
            FileReader file = new FileReader("Nikhil");
            System.out.println("file opened succesfully");
            file.close();
        } catch (IOException e) {
            System.out.println("file could not be opened/read");
            System.out.println(e.getMessage());
        }
        System.out.println("program completed");

    }
}