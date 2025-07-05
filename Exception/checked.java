package Exception;

import java.io.File;
import java.io.FileReader;
import java.io.FileNotFoundException;

public class checked {
    public static void main(String[] args) {
        // This is a checked exception example (FileNotFoundException)
        try {
            File f = new File("e://file.txt");
            FileReader fr = new FileReader(f); // FileReader reads file content
        } catch (FileNotFoundException e) {
            System.out.println("File path is wrong or file does not exist.");
            System.out.println(e.getMessage());
        }
    }
}

