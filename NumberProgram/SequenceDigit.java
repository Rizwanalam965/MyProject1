package NumberProgram;

public class SequenceDigit {
    public static void main(String[] args) {
        printSequenceDigit();
    }
    public static void printSequenceDigit(){
        int comp=1;
        for(int i=1; i<9; i++){
            int num=i;
            for(int j=i+1; j<=9; j++){
                comp= num*10+j;
                System.out.println(comp);
            }
        }
    }
}
