package Stringclass;

public class Test4 {
    

    public static void main(String[] args) {
        String s1= "Hello";
        // String s= "Hello World";
        System.out.println(s1);
        String s="jaVa";
        System.out.println(s);
        System.out.println(s.length());
        System.out.println(s.toUpperCase());
        System.out.println(s.toLowerCase());
        System.out.println(s.charAt(0));
        System.out.println(s.charAt(3));
        // in String  substring of starting index is included and end Index excluded
        System.out.println(s.substring(0,2));
        char [] c =s.toCharArray();
        for(int i=0; i<c.length;i++){
            System.out.println(c[i]);
        }

        String s2 = " India is my country not yours ";
        System.out.println(s2.substring(12));
        System.out.println(s2.indexOf('y')); // indexOf return the integer index value
        //!  find 2nd occurance of y 
        System.out.println(s2.indexOf('y',s2.indexOf('y')+1));
        //?find the last character of y
        System.out.println(s2.lastIndexOf('y'));
        System.out.println(s2.trim());
        System.out.println(s2.replace('I', 'i'));
        System.out.println(s2.contains(" x"));


    }

}
