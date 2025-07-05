package Arrays;

public class countFrequency {
    public static void main(String[] args) {
        int [] a = {10,20,30,10,40,20,10,60};
        for(int i = 0; i<a.length; i++)
        {
            int x =a[i];
            int count=0;
            if(a[i]==-1)continue;
            for(int j=0; j<a.length;j++)
            {
                if(a[j]==x)
                {
                    count++;
                    a[j]=-1;
                }
            }
            System.out.println("frequency of "+ x +" is "+ count);
        }
    }
}
