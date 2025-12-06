public class ReverseRow1 {
    public static void main(String[] args) {
        int [][] a= new int [][]{{4,6,8},
                                {5,7,2}};
        printElements(a);
        reverse(a);
        System.out.println("After Reverse ==========");
        printElements(a);
    }
    public static void reverse(int [][] a){
        int rowSize = a.length, colSize=a[0].length;
        for(int i=0;i<rowSize;i++){
            int [] rowArray =a[i];
            reverseArray(rowArray);
        }
    }
    public static void reverseArray(int [] a){
        int start =0,end=a.length-1;
        while (start<end) {
            swap(a, start++, end--);
        }
    }
    public static void swap(int []a ,int i ,int j){
        int temp = a[i];
        a[i]=a[j];
        a[j]=temp;
    }
    public static void printElements(int [][]a){
        int rowSize= a.length;
        int colSize= a[0].length;
        for(int i=0; i<rowSize;i++){
            for(int j=0;j<colSize;j++)
                System.out.print(a[i][j]+"\t");
        System.out.println();
        }
    }
}
