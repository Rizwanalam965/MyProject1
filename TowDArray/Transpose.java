public class Transpose {
    public static void main(String[] args) {
        int [][] a= new int[][]{{3,5,6},
                                {2,8,9}};
        int b [][] = transpose(a);
        printElements(a);
        System.out.println("After the Transpose");
        printElements(b);
    }
    public static int [][] transpose(int [] []a ){
        int rowSize =a.length;
        int colSize = a[0].length;
        int [][] b= new int [colSize][rowSize];
        for(int i=0; i<rowSize;i++){
            for(int j=0;j<colSize;j++)
                b[j][i]=a[i][j];
        }
        return b;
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
