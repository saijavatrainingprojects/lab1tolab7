package lab1;

public class ArrayUtils {
	// Return array sorted in ascending order
	public int[] sortAscending(int[] arr)
	{
		// Create a copy to avoid modifying the original array
        int[] sortedArr = new int[arr.length];
        System.arraycopy(arr, 0, sortedArr, 0, arr.length);

        int n = sortedArr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // Compare adjacent elements
                if (sortedArr[j] > sortedArr[j + 1]) {
                    // Swap them if they are in the wrong order
                    int temp = sortedArr[j];
                    sortedArr[j] = sortedArr[j + 1];
                    sortedArr[j + 1] = temp;
                }
            }
        }
        return sortedArr;
	}
	
	//Return array sorted in descending order.
	public int[] sortDescending(int[] arr) 
	{
		 int n = arr.length;
	        // Outer loop for passes
	        for (int i = 0; i < n - 1; i++) {
	            // Inner loop for comparisons and swaps
	            for (int j = 0; j < n - i - 1; j++) {
	                // Compare adjacent elements
	                // If the current element is less than the next element, swap them
	                // This ensures larger elements "bubble up" to the front
	                if (arr[j] < arr[j + 1]) {
	                    // Swap arr[j] and arr[j+1]
	                    int temp = arr[j];
	                    arr[j] = arr[j + 1];
	                    arr[j + 1] = temp;
	                }
	            }
	        }
	        return arr;
	 }
	
	//Return the maximum element
	int findMax(int[] arr)
	{
		if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty.");
        }

        int max = arr[0]; // Assume the first element is the maximum
        for (int i = 1; i < arr.length; i++) { // Start from the second element
            if (arr[i] > max) {
                max = arr[i]; // Update max if a larger element is found
            }
        }
        return max;
	}
	
	//Return the minimum element
	public int findMin(int[] arr)
	{
		if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty.");
        }

        int min = arr[0]; // Assume the first element is the minimum
        for (int i = 1; i < arr.length; i++) { // Start from the second element
            if (arr[i] < min) {
                min = arr[i]; // Update min if a smaller element is found
            }
        }
        return min;
	}
	
	
}
