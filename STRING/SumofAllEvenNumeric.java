package STRING;

public class SumofAllEvenNumeric {
    public static void main(String[] args) {
        String s1 = "w2e3r5t6y7";
        int sum = 0;
        for(int i=0; i<s1.length(); i++)
        {
            int c = s1.charAt(i);
            if(c>=48 && c<=57 && c%2==0)
            sum= sum+c-48;

        }
        System.out.println(sum);
    }
}
