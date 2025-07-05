package STRING;

import java.util.Scanner;

public class CheckVowelConsonant {
    public static void main(String[] args) {
        checkVowelAndConsonant();
    }
    public static void checkVowelAndConsonant(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter your Character");
        char ch = sc.next().charAt(0);
        ch=Character.toLowerCase(ch);
        if(ch=='a' || ch=='e' || ch=='i' ||ch=='o' || ch=='u'){
            System.out.println(ch +" is Vowel");
        }else
        System.out.println(ch +" is Consonant");
    }
}
