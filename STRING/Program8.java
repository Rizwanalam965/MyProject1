package STRING;

public class Program8 {
    public static void main(String[] args) {

        // ! trim()
        String s1 = "     I AM RIZWAN ALAM      ";
        System.out.println(s1);
        System.out.println(s1.trim());

        // ??! concat()
        String s2 = "Rizwan";
        String s3 = "Alam";
        System.out.println(s2.concat(s3));

        String s4 = "500";
        String s5 = "500";
        System.out.println(s4.concat(s5)); 


        //! isEmpty() ,isBlank()

        String str = ""; //no string
        String str2 = "             "; // space string

        System.out.println(str.isEmpty()); //true
        System.out.println(str2.isEmpty()); //false

        System.out.println(str.isBlank()); //true
        System.out.println(str2.isBlank()); // here space  then also true



        // ! char[] to string , String to character

        char [] c ={'m','o','h','a','n'};
        String st = new String(c);
        System.out.println(c);

        String st1= "mohan";

        char [] c1 = st1.toCharArray();
        System.out.println(c1);



        String stri ="       i am  a boy"      ;
        System.out.println(stri.trim());
        





    }
}
