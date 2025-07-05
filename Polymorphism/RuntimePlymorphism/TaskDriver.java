package Polymorphism.RuntimePlymorphism;

public class TaskDriver {
    public static void main(String[] args) {


        // Task  T = new Task();
        // T.show();



        TaskXyz  t = new TaskXyz();
        t.show();

        Task  t1 = t; //upcasting
        t1.show();

        TaskXyz  t2 = (TaskXyz) t; //downcasting
        t2.show();

        
    }
}
