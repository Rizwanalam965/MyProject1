package String2;

public class UniqueWord {
     public static void main(String[] args) {
        String s1 = "  Mohan is here and Mohan  xyz is here and mohan is and   ";
        printFrequency(s1);
    }

    public static void printFrequency(String s) {
        String [] str = s.trim().split("\s+");
        String word = str[0];
        int maxFrequency =1;
        int n = str.length;
        for(int i=0;i<n;i++){
            int count=1;
            for(int j=i+1;j<n;j++){
                if(str[i].equalsIgnoreCase(str[j])){
                    count++;
                    str[j]=str[n-1];
                    n--; j--;
                }
            }
            if(count>maxFrequency){
                maxFrequency=count;
                word=str[i];
            }
        }
        System.out.println(word+" is Highest Times");
    }
}
