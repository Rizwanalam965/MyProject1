package Stringclass;

public class Anagram {
    public static boolean checkAnagram(String s1, String s2){
        if(s1.length()==s2.length())
        {
            for(int i=0; i<s1.length(); i++)
            {
                char c = s1.charAt(i);
                int count=0;

                for(int j=0; j<s2.length(); j++)
                {
                    if(c==s2.charAt(j))
                    {
                        count++;
                        break;
                    }
                }
                if(count==0){
                    return false;
                }

            }

        }
        else{
            return false;
        }
    }
    public static void main(String[] args) {
        System.out.println(checkAnagram("boy","oby"));
    }

}
