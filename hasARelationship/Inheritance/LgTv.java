package hasARelationship.Inheritance;

public class LgTv extends Tv {
    public void watchingInHD(){
        System.out.println("watching in hd");
    }
    public static void main(String[] args) {
        LgTv l=new LgTv();
        l.switchon();
        l.watching();
    }
    
}
