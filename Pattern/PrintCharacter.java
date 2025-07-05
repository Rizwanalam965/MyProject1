package Pattern;
import java.util.Scanner;
public class PrintCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name : n");
        String name = sc.next();
       // String name= "Mohan";
        for(int i=0; i<name.length();i++)
        {
                printCharacter(name.charAt(i),sc);
        }
        sc.close();
    }
    public static void  printCharacter(char c,Scanner sc)
    {
        switch(c)
        {
            case 'A':
            case 'a':
            if(c>=('a'-97)&& c>=('A'-65)){
            PatternA.PrintA(c);
            } else {
                System.out.println("invalid");
            }
            break;
        }
    }
}
