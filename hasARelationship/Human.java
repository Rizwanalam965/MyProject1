package hasARelationship;

public class Human {
    double weight;
    Brain b;
    public void blink(){
        System.out.println("Eye is blinking");
    }
    Human(){
        b=new Brain();
    }
}
