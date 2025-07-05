package Arrays;

public class LinearSearch {
    public static void main(String[] args) {
        int [] a = {10,15,12,30,25,40,36};
        int ind = SearchElement(a,12);
        if(ind>=0)
        System.out.println("found "+ ind);
        else
        System.out.println("not found");
    }
    public static int SearchElement(int [] a , int target){
        for(int i=0; i<a.length; i++){
            if(a[i]== target)
            return i;
        }
        return -1;
    }
}
