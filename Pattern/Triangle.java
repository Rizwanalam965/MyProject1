package Pattern;

public class Triangle {
    public static void main(String[] args) {
        printPattern(5);
    }
    public static void printPattern(int n)
    {
        int star=1;
        int space=n/2;

        for(int i=1; i<=n; i++)
        {
            for(int j=1; j<=space; j++){
                System.out.print("  ");
            }
            for( int j=1; j<=star; j++){
                System.out.print("* ");
            }
            if(i<n/2+1){
                star++; space--;
            }
            else
            {
                space++; star--;
            }
            System.out.println();
        }
    }
}
