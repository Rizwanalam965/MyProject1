package STRING;

public class Word1stCharVowelOrConsonant {
    public static void main(String[] args) {
        
        word1stCharVowelOrConsonant();
    }
    public static void  word1stCharVowelOrConsonant(){
        String s1 ="abbu";
        for(int i=0;i<s1.length();i++){
            String s = s1.charAt(i);
            if(i=='a' || i=='e'|| i=='i'|| i=='o'||i=='u' ){
                System.out.println(" Word is start with Vowel "+ i);
                
            }
            else{
                System.out.println("Word is Start with consonamne");
            }
        }
    }
}
