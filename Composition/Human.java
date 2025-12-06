package Composition;

public class Human {
    
    double weight;

    public void blink(){
        System.out.println("Eye start blinking");
    }

    Brain b= new Brain();
}
