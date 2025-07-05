package Arrays.ArrayAssignment2;

import java.util.Scanner;

public class InsertElement19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Index");
        int index =sc.nextInt();
        System.out.println("Enter the value");
        int value =sc.nextInt();
        int [] a= {10,20,30,40};
        int[] y =insertElement(a,index,value);
        for(int x:y)
        System.out.print(x +" ");
    }
    public static int []  insertElement(int [] a ,int index,int value ){
        if(index<0 || index>a.length){
            System.out.println("Not valid Index provide the valid Index");
            return a;
        }
        int [] b = new  int[a.length+1];
        for(int i=0;i<b.length; i++){
            if(i<index){
                b[i]=a[i];
            }
            else if(i==index){
                b[i]=value;
            }
            else {
                b[i]= a[i-1];
            }
        }
        return b;
    }
}
