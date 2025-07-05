package practiceArray;

public class Program3 {
    public static void main(String[] args) {
        String [] s= {"abc", "cdef", "xyz", " yzxz", " ab", "ababab"};
        int count=0;
        for(String x : s){
            if(x.length() %2==0){
                System.out.println(x);
                count++;
            }
            // if(x.length()%2==1){
            //     System.out.println(x);
            //     count++;
            // }
        }
        System.out.println(count);
    }
}
