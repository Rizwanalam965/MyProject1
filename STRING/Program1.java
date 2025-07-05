package STRING;


public class Program1 {
    public static void main(String[] args) {
        String s1 = "Mohan";
        String s2 = "Mohan";
        String s3 = "mohan";
        String s4 = new String("Mohan");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4.length());

        // ! (== operator)
        //   its compare address


        String  str = "aDbcey";
        for(int i=0; i<str.length(); i++)
        {
           char c=  str.charAt(i);
           System.out.println( "c is :"+c);
        }


    }
}
