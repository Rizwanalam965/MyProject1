public class returnsum {
    public static int sum(int a,int b){
        int sum=a+b;
        return  sum;
    }
    public static void main(String args []){
        int result=sum(1,100);
        System.out.println( "The sum of a+b="  +result);
    }
}
