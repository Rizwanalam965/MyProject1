package String2;

public class PrintAllEvenSizeWord {
    public static void main(String[] args) {
        String s = "  Mohan is here  and there  or with Rohan";
        wordPrint(s);
    }

    public static void wordPrint(String s) {
        String word = "";
        for(int i=0;i<s.length(); i++){
            char c = s.charAt(i);
            if(c !=' ')
            word= word+c;
            if((c==' ' || i==s.length()-1)&&!word.isBlank()){
                if(word.length()%2==0)
                System.out.println(word);
                word ="";
            }
        }
    }
}
