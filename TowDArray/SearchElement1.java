import java.util.Scanner;

public class SearchElement1 {
    // ! Take a matrix as input from the user . Search for a given number x and print the indices at which it Occurs.

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entre the  First Matrix RowSize ");
        int row = sc.nextInt();
        System.out.print("Entre the  Second Matrix ColSize ");
        int col = sc.nextInt();
        int [][] a= new int[row][col];
        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                a[i][j]= sc.nextInt();
            }
        }

        System.out.println("Enter the Element  Which you Want to Search");
        int x = sc.nextInt();
        for(int i=0; i<row;i++){
            for(int j=0; j<col; j++){
                if(a[i][j]==x){
                    System.out.println( "X found at location at :"+ i + " "+ j);
                }
            }
        }
    }
}
