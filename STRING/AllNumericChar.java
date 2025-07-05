package STRING;
public class AllNumericChar {
    public static void main(String[] args) {
        String s1= "da5s8h7d9w0e0";
        int count=0;
        for(int i=0; i<s1.length(); i++){
            int len = s1.charAt(i);
            if(len>=48 && len<=57)  //ascii 0(ascii 48)  to 9(ascii 57)
            count++;
        }
        System.out.println(count);
    }
}
