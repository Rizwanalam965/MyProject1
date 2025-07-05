package STRING;

public class Program9 {
    public static void main(String[] args) {

        System.out.println("method no. 1  ");
        String s1 = "MOhan";
        int  str = s1.toCharArray().length;
        System.out.println(str);

        System.out.println("method no. 2  ");
        int len = s1.getBytes().length;
        System.out.println(len);

        System.out.println("method no. 3  ");
        String s2 = "Mohan";
        int count = 0;
        for(int i=0; ; i++){
            //this loop is infinite loop

            try
            {
                char c = s2.charAt(i);
                count++;
            } catch(Exception e)
            {
                break;
            }
            
        }
        System.out.println(count);


        System.out.println("method no. 4  ");
        String s3 = "mohan";
        s3 = s3+'\0';
        int  leng = s3.indexOf('\0');
        System.out.println(leng);
    }
}
