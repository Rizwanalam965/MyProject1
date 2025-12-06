package Interface;



interface Demo {
    public abstract void study();

    
}


public class Student implements Demo {
    // No need to override
    @Override
    public void study(){
        System.out.println("hii Hello");
    }
}






