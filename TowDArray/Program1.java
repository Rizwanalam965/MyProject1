public class Program1 {
    public static void main(String[] args) {
		int[][] a=new int[2][3];
		System.out.println("Row Size is: "+a.length);
		System.out.println("Col Size is: "+a[0].length);
		int rowSize=a.length;
		int colSize=a[0].length;
		System.out.println("==================");
		for(int i=0;i<rowSize;i++) {
			for(int j=0;j<colSize;j++)
				System.out.print(a[i][j]+"\t");
		System.out.println();
		}
	}
}
