package STRING;

public class Word1stCharVowelOrConsonant {
    public static void main(String[] args) {
        word1stCharVowelOrConsonant();
    }
    public static void  word1stCharVowelOrConsonant(){
        String s1 ="wbbu";
            char s = Character.toLowerCase(s1.charAt(0));
            if(s=='a' || s=='e'|| s=='i'|| s=='o'||s=='u' ){
                System.out.println(" Word is start with Vowel :"+ s);
            }
            else{
                System.out.println("Word is Start with consonent :"+s);
            }
    }
}
