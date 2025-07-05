package Exception;

import java.io.File;
import java.io.IOException;

public class io {
    public static void main(String[] args) {
        File f1 = new File("e://abc.txt");
        try{
            f1.createNewFile();
            System.out.println("file is created");
        }
        catch(IOException e){
            System.out.println("file is not created");
            System.out.println(e.getMessage());
        }
    }
}
