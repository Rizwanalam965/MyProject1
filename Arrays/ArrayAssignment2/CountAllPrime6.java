package Arrays.ArrayAssignment2;

public class CountAllPrime6 {
    public static void main(String[] args) {
        int [] a ={12,13,14,15,16,17,18,19};
     int count =    getprime(a);
     System.out.println("============");
     System.out.println("Prime Count is : "+count);
    }

    public static int getprime(int [] a){
        int count = 0,sum = 0;
        for(int p:a){
            if(checkPrime(p)){
                sum = sum+p;
                    count++;
                    System.out.println(p);
            }
        }
        System.out.println("Sum is : "+sum);
        return count;
    }
        public static boolean checkPrime(int p){
            if(p<=1){
                return false;
            }
            if(p%2==0){
                return false;
            }
            if(p==2||p==3){
                return true;
            }
            for(int i = 3;i*i<=p;i+=2){
                if(p%i==0){
                    return false;
                }
            }
            return true;
        }
    }

