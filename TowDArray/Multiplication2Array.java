import java.util.Scanner;

public class Multiplication2Array {
    public static void main(String[] args) {
        Scanner sc1 = new Scanner(System.in);
        System.out.println("Enter Row Size :");
        int row1 = sc1.nextInt();
        System.out.println("Enter Col Size :");
        int col1 = sc1.nextInt();
        int [][] a =new int[row1][col1];

        Scanner sc2 = new Scanner(System.in);
        System.out.print("Enter Row Size :");
        int row2 = sc2.nextInt();
        System.out.print("Enter Col Size :");
        int col2 = sc2.nextInt();
        int [][] b =new int[row2][col2];
        
    }
    public static void fillElements(int[][] a) {
		Scanner sc1=new Scanner(System.in);
		int rowSize=a.length;
		int colSize=a[0].length;
		for(int i=0;i<rowSize;i++) {
			for(int j=0;j<colSize;j++) {
				System.out.print("Enter the element: ");
				a[i][j]=sc1.nextInt();
			}
		}

        Scanner sc2=new Scanner(System.in);
		int rowSize2=a.length;
		int colSize2=a[0].length;
		for(int i=0;i<rowSize;i++) {
			for(int j=0;j<colSize;j++) {
				System.out.print("Enter the element: ");
				b[i][j]=sc2.nextInt();
			}
		}
	}

    public static void printElements(int[][] a) {
		int rowSize=a.length;
		int colSize=a[0].length;
		for(int i=0;i<rowSize;i++) {
			for(int j=0;j<colSize;j++)
				System.out.print(a[i][j]+"\t");
		System.out.println();
		}


        int rowSize2=a.length;
		int colSize2=a[0].length;
		for(int i=0;i<rowSize2;i++) {
			for(int j=0;j<colSize2;j++)
				System.out.print(b[i][j]+"\t");
		System.out.println();
		}
	}
}
