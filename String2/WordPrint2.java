package String2;

public class WordPrint2 {
    public static void main(String[] args) {
        String s = "  Mohan is here  and there";
        wordPrint(s);
    }

    public static void wordPrint(String s) {
        String word = "";
        for(int i=0;i<s.length(); i++){
            char c = s.charAt(i);
            if(c !=' ')
            word= word+c;
            if((c==' ' || i==s.length()-1)&&!word.isBlank()){
                System.out.println(word);
                word ="";
            }
        }
        
    }
}
