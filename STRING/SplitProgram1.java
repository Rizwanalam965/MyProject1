package STRING;

public class SplitProgram1 {
    public static void main(String[] args) {
        String s="MohanandSohan";
        String [] str =s.split("a");
        System.out.println(s.length());
        for(String x: str){
            System.out.println(x);
        }
    }
}
