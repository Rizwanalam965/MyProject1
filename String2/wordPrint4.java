package String2;

public class wordPrint4 {
     public static void main(String[] args) {
        String s = "  Mohan is here  ";
        wordPrint(s);
    }

    public static void wordPrint(String s) {
        String word = "";
        for(int i=0;i<s.length(); i++){
            char c = s.charAt(i);
            if(c !=' ')
            word= c+word;
            if((c==' ' || i==s.length()-1)&&!word.isBlank()){
                System.out.println(word);
                word ="";
            }
        }
        
    }
}
