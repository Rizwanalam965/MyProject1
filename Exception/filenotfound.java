package Exception;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.File;

public class filenotfound {
    public static void main(String[] args) {
        try{
            File f1 = new File("e://abc.txt");
            FileReader fr = new FileReader(f1);
        }
        catch(FileNotFoundException e){
            System.out.println("file does Not exist");
            System.out.println(e.getMessage());
        }
    }
}
