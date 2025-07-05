package STRING;

public class Program5 {
    public static void main(String[] args) {
        String s1 = new String("Mohan"); //present in HeapArea
        String s2 =  new String("john").intern(); // present in scp
        String s3 = "john"; //  present in scp
        String s4 = "Mohan"; //present in sep (String constant pool area )

        System.out.println(s1==s4);
        System.out.println(s2==s3); //true


        String s5 = new String("John");
        String s6 = new String("John").intern();
        String s7 = "John";
        String s8 = new String("John");
        System.out.println(s6==s7); //true
        System.out.println(s7==s8); //false
        System.out.println(s5==s8); //false


        
    }
}
