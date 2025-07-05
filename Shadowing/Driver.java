package Shadowing;

public class Driver {
    public class ParentDriver {
        public static void main(String[] args) {
            Child ch = new Child();
            Parent p = ch;
            p.m1();
            
            Child c1 = (Child)p;
            c1.m1();
        }
    }
}
