package Inheritance;

public class SimTest {
    public static void main(String[] args) {
        Airtel a=new Airtel();
        Sim s=a; //upcasting    child type  converting into parent type data

       Airtel a1 =(Airtel)s; //downcasting   parent type of date  convert in child type of data
        a1.activate();


    //    Jio j= (Jio)s; // class CastException
    }
}
