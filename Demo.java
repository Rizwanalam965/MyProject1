public class Demo {
    int a;
    public void value(){
        System.out.println(this.a);
    }
    public static void main(String[] args) {
        Demo d =new Demo();
        d.value();
    }
}
