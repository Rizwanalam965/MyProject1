package String2;

public class WordFrequency {
    public static void main(String[] args) {
        String s1 = "  Mohan is here and Mohan  xyz is here and mohan is and is  ";
        printFrequency(s1);
    }

    public static void printFrequency(String s) {
        String [] str = s.trim().split("\s+");
        int n = str.length;
        for(int i=0;i<n;i++){
            int count=0;
            for(int j=i+1;j<n;j++){
                if(str[i].equalsIgnoreCase(str[j])){
                    count++;
                    str[j]=str[n-1];
                    n--; j--;
                }
            }
            System.out.println(str[i] +" is "+count+" Times");
        }
    }
}
