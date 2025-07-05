
public class BasicQuestions {

	public static void main(String[] args) {
		int[][] a = new int[][] { { 10, 20, 30 },
				{ 40, 50, 60 } };
		int[][] b = new int[][] { { 10, 20, 30 },
				{ 40, 50, 60 } };

		if (isEqual(a, b)) {
			System.out.println("Is Equal");
		} else {
			System.out.println("Is not Equal!!!");
		}
	}

	public static boolean isEqual(int[][] a, int[][] b) {
		int rowSize1 = a.length, colSize1 = a[0].length;
		int rowSize2 = b.length, colSize2 = b[0].length;

		if (rowSize1 != rowSize2 || colSize1 != colSize2) {
			return false;
		}
		for (int i = 0; i < rowSize1; i++) {
			for (int j = 0; j < colSize1; j++) {
				if (a[i][j] != b[i][j])
					;
			}
		}
		return false;
	}
}
