package Interface;


interface Demo {
    void abc();
    default void show(){
        System.out.println("Demo Interface show method");
    }
    
}

interface MyDemo {
    default void show(){
        System.out.println("MyDemo Interface method");
    }

}

class DemoImp implements Demo,MyDemo {

    public void abc(){
        System.out.println("in abc Method");
    }

    // ! This is one way to achieve Multiple Inheritance
    // public  void show(){
    //     System.out.println("DemoImp Show method");
    // }


    // ! This is 2nd way to achieve Multiple Inheritance
    @Override
    public  void show(){
        // Demo.super.show(); // here i am Getting Error i Dont  know why
        MyDemo.super.show();

    }

}

public class InterfaceDemo {
    public static void main(String[] args) {
        DemoImp d = new DemoImp();
        d.abc();
        d.show();
    }
}
