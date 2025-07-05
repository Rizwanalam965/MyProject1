package STRING.Assignment;

public class Anagram87 {
    public static void main(String[] args) {
        String s1 = "Silent";
        String s2 = "listen";
        boolean b = isAnagram(s1,s2);
        System.out.println(b);
    }
    public static boolean isAnagram(String s1, String s2){
        if(s1.length()!=s2.length()){
            return false;
        }
        int [] freq1 = getFrequency(s1);
        int [] freq2 = getFrequency(s2);
        for(int i=0; i<26;i++){
            if(freq1[i] !=freq2[i])
            return false;
        }
        return true;
    }

    public static int[] getFrequency(String s) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            if (c >= 65 && c <= 90) {
                freq[c - 65]++;
            } else if (c >= 97 && c <= 122) {
                freq[c - 97]++;
            }
        }
        return freq;

    }
}
