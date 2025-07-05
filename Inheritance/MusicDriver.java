package Inheritance;

public class MusicDriver {
    public static void main(String[] args) {
        Mobile  m = new Mobile();

        MusicPlayer mp = m;  //upcasting
        mp.play();

        // mp.startGame(); 
        // disadvantage of upcasting is we cannot access with the help of parent type of reference we cant access the child method.
    }
}
