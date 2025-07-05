package STRING;
import java.util.*;

public class Program3 {
    public static void main(String[] args) {

        // ! COnvert String into character array
        
        String s1 = "cabd";
        char [] a =s1.toCharArray();
        for(char x : a)
        {
            System.out.print(x+" ");
        }

        System.out.print("\n toChatArray is return Array :"+a);

    }
}
