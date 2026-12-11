import java.io.FileReader;
import java.io.IOException;

public class throwsdemo {
    static void readfile() throws IOException {
        FileReader read = new FileReader("data.text");
        System.out.println("the file is being opened ");
        read.close();
    }

    public static void main(String args[]) {
        try {
            readfile();
        } catch (IOException e) {
            System.out.println("the file couldnt be opened " + e.getMessage());
        }
        System.out.println("program completed ");
    }
}
