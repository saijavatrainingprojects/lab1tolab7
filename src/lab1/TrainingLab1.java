package lab1;

public class TrainingLab1 {
public static void main(String[] args)
{
	
	// Trim leading/trailing spaces and remove extra spaces between words.
	String original = "   This  is   an example   string.   ";
    String normalized = StringUtils.normalize(original);
    System.out.println("Original: '" + original + "'");
    System.out.println("Normalized: '" + normalized + "'");
    
    //Check if the string reads the same forwards and backwards.
    String checkPalindrome="level";
    System.out.println(StringUtils.isPalindrome(checkPalindrome));
    
    //Count how many times a word appears in a sentence.
    String checkwordCount="java is java and java rocks";
    String word="java";
    System.out.println(StringUtils.countOccurrences(checkwordCount, word));
    
    //Convert a sentence into title case (first letter uppercase).
    String checkmessy="java utility LAB";
    System.out.println(StringUtils.toTitleCase(checkmessy)); 
    
    // Return array sorted in ascending order
    ArrayUtils arr=new ArrayUtils();
    int[] originalArray = {55, 90, 12, 67};
    int[] result=arr.sortAscending(originalArray);
    for (int num : result) {
        System.out.print(num + " ");
    }
    System.out.println();
    
    // Return array sorted in descending order
    int[] result1=arr.sortDescending(originalArray);
    for (int num : result1) {
        System.out.print(num + " ");
    }
    System.out.println();
    
    //Return the maximum element
    int[] numbers = {12, 2, 89, 34, 7, 60};
    int maximum = arr.findMax(numbers);
    System.out.println("The maximum element is: " + maximum);
    
    //Return the minimum element
    int minimum = arr.findMin(numbers);
    System.out.println("The minimum element is: " + minimum);
    
    
}

}
