package Sorting;

import java.util.Scanner;

class MergeSort2 {
    public static void main(String[] args) {
        int[] arr1 = { 20, 18, 30, 15, 18, 100, 17, 32 };
        System.out.println("Before Sorting :");
        for (int x : arr1)
            System.out.print(x + " ");

        divide(arr1, 0, arr1.length - 1);

        System.out.println("\nAfter Sorting :");
        for (int x : arr1)
            System.out.print(x + " ");

    }

    // Divide ===>logn
    public static void divide(int[] a, int low, int high) {
        if (low < high) {
            int mid = low + (high - low) / 2;
            divide(a, low, mid);
            divide(a, mid + 1, high);
            merge(a, low, mid, high);
        }
    }

    public static void merge(int[] a, int low, int mid, int high) {
        int[] merged = new int[high - low + 1];
        int indx1 = low, indx2 = mid + 1, x = 0;
        while (indx1 <= mid && indx2 <= high) {
            if (a[indx1] < a[indx2])
                merged[x++] = a[indx1++];
            else
                merged[x++] = a[indx2++];
        }
        while (indx1 <= mid)
            merged[x++] = a[indx1++];
        while (indx2 <= high)
            merged[x++] = a[indx2++];
        for (int i = low, j = 0; j < merged.length; i++, j++)
            a[i] = merged[j];
    }
}
