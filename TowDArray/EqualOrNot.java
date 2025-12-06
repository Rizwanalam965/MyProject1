public class EqualOrNot {
    public static void main(String[] args) {
        int [][] a= new int[][] {{2,3,4},
                                {3,8,5}};
        int [][] b= new int[][] {{2,3,4},
                                {3,8,5},
                                {8,5,7}};
        if(isEqual(a,b))
        System.out.println("Both are same");
        else
        System.out.println("Both Are Not Same");
    }
    public static boolean isEqual(int [][] a,int [][]b){
        int rowSize1= a.length , colSize1 = a[0].length;
        int rowSize2 = b.length , colSize2 = b[0].length;
        if((rowSize1==rowSize2 && colSize1==colSize2)){
            for(int i=0 ; i<rowSize1; i++){
                for(int j=0; j<colSize1; j++)
                if(a[i][j]!= b[i][j])
                    return false;
            }
        }else
        return false;
    return true;
    }
}
