package STRING;

public class Split {
    public static void main(String[] args) {
        String s1 = "Java-is-the-High-Level-Language";
        String [] word =s1.split("-");
        for(String s:word){
            //for Each Loop
            System.out.println(s);
        }
    }
}
