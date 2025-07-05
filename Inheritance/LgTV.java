package Inheritance;

public class LgTV extends ElectronicTV {
    public  void  superlgtv()
    {
        System.out.println("lgtv is best Super TV");
    }

    public static void main(String[] args) {
        LgTV  lg = new LgTV();
        lg.Tv();
        lg.item();
    }
}

