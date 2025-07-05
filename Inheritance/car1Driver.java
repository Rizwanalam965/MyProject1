package Inheritance;

public class car1Driver {
    public static void main(String[] args) {
        Tatanano tn=new Tatanano();
        car1 c=tn;//upcasting
        c.drive();
        // c.playmusic();
        Tatanano t=(Tatanano)c; //downcasting explicitly  we will do  to use typecast  operator
        t.playmusic();
        t.drive();
        

    }
}
