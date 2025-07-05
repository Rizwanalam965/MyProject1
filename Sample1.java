public class Sample1 {
    public static void main(String[] args) {
        int [] p = new int[4];
        p[0]='a';
        p[1]='b';
        p[2]='c';
        p[3]='d';

        int  i=0;
        do{
            System.out.println(p[i]);
            i++;
        } while(i<p.length);
      }
}
