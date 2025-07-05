package STRING;

public class CountAllcharaWithoutSpecialchar {
    public static void main(String[] args) {
        String s1 = "abc@#de$g&";
        int count =0;
        for(int i=0; i<s1.length(); i++)
        {
            int c = s1.charAt(i);
            if(!(c>=32 && c<=126 ))
            count++;
        }
        System.out.println(count);
    }
}
