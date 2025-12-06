package String2;

public class LargestWord {
    public static void main(String[] args) {
        String s = "  Mohan is here Manmohan is there  ";
        System.out.println(s);
        String largest =getLargestWord(s);
        System.out.println(largest);
    }

    public static String getLargestWord(String s) {
        String word = ""; String largest="";
        for(int i=0;i<s.length(); i++){
            char c = s.charAt(i);
            if(c !=' ')
            word= word+c;
            if((c==' ' || i==s.length()-1)&&!word.isBlank()){
                if(word.length()>largest.length())
                    largest=word;
                    word ="";
            }
        }
        return largest;
    }
}
