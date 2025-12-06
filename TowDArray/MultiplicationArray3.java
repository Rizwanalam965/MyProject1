import java.util.Scanner;

public class MultiplicationArray3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter First Matrix Row Size");
        int r1 =sc.nextInt();
        System.out.println("Enter First Matrix col Size");
        int c1 = sc.nextInt();
        int [][] a= new int[r1][c1];
        for(int i=0; i<r1; i++){
            for(int j=0; j<c1;j++){
                a[i][j]=sc.nextInt();
            }
        }


        System.out.println("Enter Second Matrix Row Size");
        int r2 =sc.nextInt();
        System.out.println("Enter Second Matrix col Size");
        int c2 = sc.nextInt();
        int [][] b= new int[r2][c2];
        for(int i=0;i<r2; i++){
            for(int j=0; j<c2;j++){
                b[i][j]=sc.nextInt();
            }
        }


        System.out.println("Matrix 1");
        printMatrix(a);
        System.out.println("Matrix 2");
        printMatrix(b);
        multiply(a,r1,c1,b,r2,c2);
    }
    public static void multiply(int [][] a, int r1,int c1, int [][]b, int r2,int c2){
        if(c1 != r2){
            System.out.println("invalid Input  for mul matrix, Provide the Right Dimension");
        }
        int [][] mul =new int[r1][c2];
        for(int i=0;i<r1;i++){
            for(int j=0; j<c1; j++){
                for(int k=0;k<c1;k++){
                    mul[i][j] += a[i][k]*b[k][j];
                }
            }
        }
        System.out.println("multiplication of 2 Matrix ");
        printMatrix(mul);
    }
    public static void printMatrix(int [][] a){
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[0].length;j++){
                System.out.print(a[i][j]+"\t");
            }
            System.out.println();
        }
    }
}
