package Inheritance;
import java.util.Scanner;

public class VegDriver {
    public static void main(String[] args) {
            Veg v;
            Scanner sc =new Scanner(System.in);
            System.out.println("which vegetable you want to eat 1.tomato  2.potato  3beans");
            int c= sc.nextInt();
            if(c==1){
                v=new Tomato();
                System.out.println(v);
            }
            else if(c==2 ){
                v=new Potato();
                System.out.println(v);
            }
            else if(c==3){
                v=new Beans();
                System.out.println(v);
            }
        }
}
