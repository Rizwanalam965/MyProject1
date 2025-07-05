package Arrays;

public class Missing1stPositive {
    public static void main(String[] args) {
        int[] a = { 5, 2, -3, 12, 15 };
        isMissingPositive(a);
    }

    public static int isMissingPositive(int[] a) {
        int n = a.length;
        for (int i = 0; i < n; i++) {
            if (a[i] <= 0 || a[i] > n) {
                a[i] = -1;
            }
        }
        for (int i = 0; i <n; i++) {
            if(a[i]<=n)
            a[a[i]-1]=a[i];
            a[i]=0;

        }
        for (int i = 0; i < n; i++) {
            if (a[i] == 0 || a[i]==-1)
            System.out.println(i + " First Missing number in Array");
        }
        return n+1;

    }
}
