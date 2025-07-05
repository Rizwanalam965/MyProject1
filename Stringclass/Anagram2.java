package Stringclass;

public class Anagram2 {

    public static boolean isAnagram(String s1, String s2)
    {
        if(s1.length()==s2.length())
        {
            for(int i=0; i<s1.length(); i++)
            {
                char c =s1.charAt(i);
                if(!s2.contains(c+""))
                return
                true;
            }
        }
        else
        return false;
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("java","ajpt"));
    }

}
