package STRING;

public class CountAllCharawithoutSpace {
    public static void main(String[] args) {
        String s1 = "acbr ds a d f0";
        int count =0;
        for(int i=0; i<s1.length(); i++)
        {
            int len =s1.charAt(i);
            if(len != ' ')
            count++;
        }
        System.out.println(count);
    }
}
