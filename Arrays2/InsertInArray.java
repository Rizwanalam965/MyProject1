package Arrays2;

import java.util.Scanner;

public class InsertInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Index");
        int index = sc.nextInt();
        System.out.println("Enter the value");
        int value = sc.nextInt();
        int[] a = { 10, 20, 30, 40, 50 };
        for(int x:a)
        System.out.print(x+" ");
        int[] c = insertInArray(a, index, value);
        for (int p : c)
            System.out.print(p+" ");
    }

    public static int[] insertInArray(int[] a, int index, int value) {
        if(index>a.length || index<0){
            System.out.println("Please Provide The valid Index");
            return a;
        }
        int[] b = new int[a.length + 1];
        for (int i = 0; i < b.length; i++) {
            if (i < index) {
                b[i] = a[i];
            } else if (i == index) {
                b[i] = value;
            } else if (i > index) {
                b[i] = a[i-1];
            }
        }
        return b;
    }
}
