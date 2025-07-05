package Arrays;

public class getFrequency {
    public static void main(String[] args) {
        // !To Find This Frequency  Method is 1
        int a [] = {10,20,30,10,20,10,30,10,5,9,8};
        getfrequency(a);
        // for(x:a)
        // System.out.println(x);

    }

    public static void  getfrequency(int []a)
    {
        int [] freq = new int[101];
        for(int i=0; i<a.length; i++)
        {
            freq[a[i]]++;
        }
    for(int i=0; i<freq.length; i++)
    {
        if(freq[i]>0)
        {
            System.out.println(i + "  is "+ freq[i] + " times ");
        }
    }
}
}

