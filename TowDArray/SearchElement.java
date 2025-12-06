import java.util.Scanner;

public class SearchElement {
    public static void main(String[] args) {
		// ! Take a matrix as input from the user . Search for a given number x and print the indices at which it Occurs.
		// Traverse
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Row Size: ");
		int n=sc.nextInt();
		System.out.println("Enter Col Size: ");
		int m=sc.nextInt();
		int[][] a=new int[n][m];


		fillElements(a);
		System.out.println("Enter  the elements of array Which you want to Search Element in Matrix: ");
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
		Scanner sc = new Scanner(System.in);
		int x = sc.nextInt();
		int rowSize=a.length;
		int colSize=a[0].length;
		for(int i=0;i<rowSize;i++) {
			for(int j=0;j<colSize;j++)
            if(a[i][j]==x){
                System.out.print("x Found at location "+ i+" "+ j);
            }
		System.out.println();
		}
	}
}
