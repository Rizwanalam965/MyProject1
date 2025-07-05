public class Mobileb {
    double ss;
    battery b;

    Mobileb(){

        b= new battery();
    }
    public void capture(battery b){
        System.out.println("capturing");
    }

    public void call(){
        System.out.println("calling");
    }
    public static void main(String[] args) {
        Mobileb m =new Mobileb();
        m.capture(m.b);
        System.out.println(m.b);
    }
}
