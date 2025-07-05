package Arrays.ArrayAssignment2;

public class RemoveDuplicates31 {
    public static void main(String[] args) {
        int[] a = { 10, 20, 30, 10, 20, 40, 50, 12, 12 };
        removeDuplicate(a);

    }

    public static void removeDuplicate(int[] a) {
        int n = a.length - 1;
        for (int i = 0; i <= n; i++) {
            int count = 1;
            for (int j = i + 1; j <= n; j++) {
                if (a[i] == a[j]) {
                    count++;
                    a[j] = a[n];
                    n--;
                    j--;
                }
            }
            System.out.print(a[i]+" ");
        }

    }
}
