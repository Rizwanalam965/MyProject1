public class HeapSort {
	public static void main(String[] args){
		int[] arr1 = {20, 18, 30, 24, 16, 21, 15, 18, 100, 17, 32};
		System.out.println("Before Sorting :");
		for(int x:arr1)
			System.out.print(x+" ");
		heaSort(arr1);
		System.out.println("\nAfter Sorting :");
		for(int x:arr1)
			System.out.print(x+" ");
	}
	public static void heaSort(int[] a){
		int n=a.length;
		//logn time
		for(int i=n/2-1;i>=0;i--)
			heapify(a, n, i);
		//n time to remove
		for(int i=n-1;i>=0;i--){
			swap(a, i, 0);
			heapify(a, i, 0);
		}
	}
	public static void heapify(int[] a, int n, int i){
		int largest=i;
		int left=2*i+1, right=2*i+2;
		if(left< n && a[left]>a[largest])
			largest=left;
		if(right<n && a[right]>a[largest])
			largest=right;
		if(i!=largest){
			swap(a, i, largest);
			heapify(a, n, largest);
		}
	}
	public static void swap(int[] a, int i, int j){
		int temp=a[i];
		a[i]=a[j];
		a[j]=temp;
	}
}
