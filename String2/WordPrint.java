package String2;

public class WordPrint {
    public static void main(String[] args) {
        String s = "    Mohan is here   ";
        wordPrint(s);
    }

    public static void wordPrint(String s) {
        String[] str = s.trim().split("\s+");
        for (String k : str)
            System.out.println(k);
    }
}
