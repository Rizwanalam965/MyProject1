package String2;

public class WordPrint6 {
    public static void main(String[] args) {
        String s = "  Mohan is here ";
        wordPrint(s);
    }
    public static void wordPrint(String s) {
        String word = "";
        for(int i=s.length()-1;i>=0; i--){
            char c = s.charAt(i);
            if(c !=' ')
            word=word+c;
            if((c==' ' || i==s.length()-1)&&!word.isBlank()){
                System.out.println(word);
                word ="";
            }
        }
    }
}
