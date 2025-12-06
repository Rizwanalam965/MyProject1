package Sorting;

public class BinarySearchRecursion {
    public static void main(String[] args) {
        int[] a = { 16, 19, 20, 30, 50, 90 };

        System.out.println(binarySearchRecursion(a, 0, a.length, 50));

    }

    public static int binarySearchRecursion(int[] a, int si, int ei, int target) {

        if (si < ei) {

            int mid = si + (ei - si) / 2;
            if (a[mid] == target)
                return mid;
            if (a[mid] > target)
                return binarySearchRecursion(a, mid - 1, si, target);
            else
                return binarySearchRecursion(a, mid + 1, ei, target);

        }
        return -1;

    }
}
