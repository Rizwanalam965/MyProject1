package Arrays;

public class Program3 {
    public static void main(String[] args) {

        String[] s = { "abc", "xyz", "xz", "abcdef", "df", "yzx" };
        String big = s[0];
        for (int i = 0; i < s.length; i++) {

            if (s[i].length() > big.length())
                big = s[i];

        }
        System.out.println(big);
    }
}
