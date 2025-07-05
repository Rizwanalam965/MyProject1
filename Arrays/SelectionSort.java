package Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] a = { 12, 25, 10, 8, 15 };
        selectionSort(a);
        for(int x:a)
        System.out.print(x+" ");
    }

    public static void selectionSort(int[] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (a[j] < a[minIndex])
                    minIndex = j;
            }
            int temp = a[i];
            a[i] = a[minIndex];
            a[minIndex] = temp;
        }
    }
}
