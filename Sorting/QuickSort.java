import java.util.Scanner;
class QuickSort{
	public static void main(String[] args){
		int[] arr1 = {20, 18, 30, 15, 18, 100, 17, 32};
		System.out.println("Before Sorting :");
		for(int x:arr1)
			System.out.print(x+" ");
		quickSort(arr1, 0, arr1.length-1);
		System.out.println("\nAfter Sorting :");
		for(int x:arr1)
			System.out.print(x+" ");
	}
	public static void quickSort(int[] a, int low, int high){
		if(low<high){
			int partitionIndex=partition(a, low, high);
			quickSort(a, low, partitionIndex-1);
			quickSort(a, partitionIndex+1, high);
		}
	}
	public static int partition(int[] a, int low, int high){
		int mid=low+(high-low)/2;
		int pivot=a[mid];
		swap(a, mid, high);
		int i=low;
		for(int j=low;j<high;j++){
			if(a[j]<pivot)
				swap(a, i++ , j);
		}
		swap(a, i, high);
	return i;
	}
	public static void swap(int[] a, int i, int j){
		int temp=a[i];
		a[i]=a[j];
		a[j]=temp;
	}

}