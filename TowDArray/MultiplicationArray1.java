import java.util.Scanner;

public class MultiplicationArray1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the First Array Row :");
        int row1 = sc.nextInt();
        System.out.print("Enter the  First Array Col :");
        int col1 = sc.nextInt();
        int  [][] a = new int[row1][col1];
        int rowSize1 =a.length, colSize1=a[0].length;
        for(int i=0;i<rowSize1;i++){
            for(int j=0;j<colSize1;j++){
                System.out.print("Enter the First Array Element :");
                a[i][j]=sc.nextInt();
            }
        }


        System.out.print("Enter the Second Array  Row :");
        int row2 = sc.nextInt();
        System.out.print("Enter the Second Array Col :");
        int col2 = sc.nextInt();
        int  [][] b = new int[row2][col2];
        int rowSize2 =a.length, colSize2=b[0].length;
        for(int i=0;i<rowSize2;i++){
            for(int j=0;j<colSize2;j++){
                System.out.print("Enter the Second Array Element :");
                b[i][j]=sc.nextInt();
            }
        }

        if(col1 != row2){
            System.out.println("Invalid input");
            return;
        }

        // ! Multiplication
        int [][] prod = new int [row1][col2];
        for(int i=0; i<prod.length; i++){
            for(int j=0; j<prod[0].length; j++){
                for(int k=0; k<col1; k++)
                prod[i][j] += a[i][k]* b[k][j];
            }
        }

        // ! Print
        for(int i=0; i<prod.length; i++){
            for(int j=0; j<prod[0].length; j++)
                System.out.print(prod[i][j] +"\t");
        System.out.println();
        }
    }
}
