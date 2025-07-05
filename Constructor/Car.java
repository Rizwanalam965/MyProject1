package Constructor;

public class Car {
    static int  count=0;
    Car(){
        count++;
        System.out.println("car object "+ count + " is create");
    }
}
