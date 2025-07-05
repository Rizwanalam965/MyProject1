package STRING.Assignment;

public class Pangram88 {
    public static void main(String[] args) {
    boolean result = isPangram("The quick brown fox jumps over the lazy dog");
        System.out.println("Is Pangram is ? " + result);

    }
    public static boolean isPangram(String s) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            if (c >= 65 && c <= 90) {
                freq[c - 65]++;
            } else if (c >= 97 && c <= 122) {
                freq[c - 97]++;
            }
        }
        for(int i=0; i<26; i++){
            if(freq[i]==0){
                return false;
            }
        }
        return true;
    }
}
