public class Nano {
    int n;
    public void test(){
        int n=20;
        System.out.println(n);
        System.out.println(this.n);
    }
    public static void main(String[] args) {
        Nano n= new Nano();
        n.test();
    }
}
