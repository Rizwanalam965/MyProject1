package Wrapper;

public class program {

    public static void main(String[] args) {
        int a= 7;
        Integer i = Integer.valueOf(a); //Boxing
        System.out.println( "primitive data "+ a);
        System.out.println("Non primitive data"+ i);
    }

}
