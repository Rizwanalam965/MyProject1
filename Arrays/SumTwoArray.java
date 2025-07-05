package Arrays;

public class SumTwoArray {
    public static void main(String[] args) {
        int[] a = { 1, 2, 3 };
        int[] b = { 4, 5, 6 };
        int[] arr = new int[a.length+b.length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < i; j++) {
                for (int k = 0; k < i; k++) {
                    if (i== j) {
                        arr[k] = a[i] + a[j];
                        System.out.print(arr[k]);
                    }
                }
            }
        }
    }
}
