public class Sample2 {
    public static void main(String[] args) {
        double [] d = new double[5];
        d[0]='a';
        d[1]=5;
        d[2]=6.5f;
        d[3]=9.0;
        d[4]=100;
        int i=0;
        while (i<d.length) {
            System.out.println(d[i]);
            i++;
        }

    }
}
