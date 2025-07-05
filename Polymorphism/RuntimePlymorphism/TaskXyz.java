package Polymorphism.RuntimePlymorphism;

public class TaskXyz extends Task {
    public void show(){
        // super.show();// if we write super.show(); then first parent class method will be execuetd then child class method will executed
        System.out.println("2");
    }
}
