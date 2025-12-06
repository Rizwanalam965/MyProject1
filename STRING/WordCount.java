package STRING;

public class WordCount {
    public static void main(String[] args) {
        String s1 = " Mohan is here and there ";
        System.out.println(getWordCount(s1));
    }

    public static int getWordCount(String s1){
        return s1.trim().split("s\\+").length;
    }
}
