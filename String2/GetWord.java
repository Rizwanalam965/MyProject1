package String2;

public class GetWord {
    public static void main(String[] args) {
        String s = "  Mohan is here  ";
        System.out.println(s);
        String res =getWord(s);
        System.out.println(res);
    }

    public static String getWord(String s) {
        String word = ""; String finalWord="";
        for(int i=0;i<s.length(); i++){
            char c = s.charAt(i);
            if(c !=' ')
            word= word+c;
            if((c==' ' || i==s.length()-1)&&!word.isBlank()){
                finalWord=finalWord+word;
                word ="";
            }
        }
        return finalWord.trim();
    }
}
