package Interface;

public interface Test {

    int a=10;// public static final int a=10;

    void m1();// public abstract void m1();

    public static void main(String[] args) {
        System.out.println("concrete method of interface");
        System.out.println(a);
        // a=20; //cannot reinitilize the variable
    }

    private void f1(){
        System.out.println("private method of interface, private method cant access outside of class ");

    }

    default void work(){
        System.out.println("default method of an interface");
    }
    

}
