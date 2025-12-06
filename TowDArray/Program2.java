public class Program2 {
    public static void main(String[] args) {
        int [][] a= new int[2][3];
        PrintArray(a);
    }
    public static void PrintArray(int [][] a){
        int rowSize = a.length;
        int colSize= a[0].length;
        for(int i=0;i<rowSize;i++){
            for(int j=0;j<colSize;j++){
                System.out.print(a[i][j]+"\t");
            }
            System.out.println();
        }
    }
}
