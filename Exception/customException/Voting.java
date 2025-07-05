package Exception.customException;

import java.util.Scanner;

public class Voting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Age");
        int age = sc.nextInt();
        try{
            if(age<18){
            throw new YoungerAgeException("You are Not Eligible for Vote");
        }else{
            System.out.println("You Can vote");
        }
        }catch(YoungerAgeException e){
            System.out.println(e);
        }
    }
}
