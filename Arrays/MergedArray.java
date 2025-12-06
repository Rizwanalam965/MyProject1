package Arrays;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Arrays;

public class MergedArray {
    public static void main(String[] args) {

        // ! Logic First Method

        // int [] arr1 = {1,2,3};
        // int [] arr2 = {4,5,6};
        // ArrayList <Integer> MergedArray = new ArrayList<>();

        // for(int n:arr1) {
        //     MergedArray.add(n);
        // }
        // for(int n:arr2) {
        //     MergedArray.add(n);
        // }
        // System.out.println(MergedArray);

        // ! Logic Second Method

        Integer [] arr1 = {1,2,3};
        Integer [] arr2 = {4,5,6};

        ArrayList <Integer>  mergedList = new ArrayList<>();

        // Collections.addAll(mergedList,arr1);
        // Collections.addAll(mergedList,arr2);

        // System.out.println("MergedArray "+ mergedList);

        // ! Logic Third Method

        mergedList.addAll(Arrays.asList(arr1));
        mergedList.addAll(Arrays.asList(arr2));
        System.out.println("MergedArray "+ mergedList);


    }
}
