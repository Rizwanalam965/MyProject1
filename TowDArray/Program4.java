import java.util.Scanner;

public class Program4 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Row Size: ");
		int n=sc.nextInt();
		System.out.println("Enter Col Size: ");
		int m=sc.nextInt();
		int[][] a=new int[n][m];
		fillElements(a);
		System.out.println("All the elements of array are: ");
		printElements(a);
	}
	public static void fillElements(int[][] a) {
		Scanner sc=new Scanner(System.in);
		int rowSize=a.length;
		int colSize=a[0].length;
		for(int i=0;i<rowSize;i++) {
			for(int j=0;j<colSize;j++) {
				System.out.print("Enter the element: ");
				a[i][j]=sc.nextInt();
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
	}

}