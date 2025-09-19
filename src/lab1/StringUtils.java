package lab1;

public class StringUtils {
	// Trim leading/trailing spaces and remove extra spaces between words.
	public static String normalize(String input) {
		// Step 1: Trim leading and trailing spaces
        String trimmedString = input.trim();
        // Step 2: Replace multiple spaces between words with a single space
        // "\\s+" matches one or more whitespace characters
        // " " replaces them with a single space
        String normalizedString = trimmedString.replaceAll("\\s+", " ");
        return normalizedString;
	}

	//Check if the string reads the same forwards and backwards.
	public static boolean isPalindrome(String input)
	{
		 int n = input.length();
	        for (int i = 0; i < n / 2; i++) {
	            if (input.charAt(i) != input.charAt(n - i - 1)) {
	                return false;
	            }
	        }
	        return true;
	 }
	
    //Count how many times a word appears in a sentence.
	public static int countOccurrences(String text, String word) {
		int count=0;
		String temp[] = text.split(" ");
		
		for (int i = 0; i < temp.length; i++) {
		if (word.equals(temp[i]))
		count++;
		}
		return count;
	}
	
    //Convert a sentence into title case (first letter uppercase).
	public static String toTitleCase(String input)
	{
		
		if (input == null || input.isEmpty()) {
            return input;
        }
		StringBuilder titleCase = new StringBuilder();
        boolean convertNext = true; // Flag to indicate if the next character should be capitalized

        for (char ch : input.toCharArray()) {
            if (Character.isSpaceChar(ch)) {
                convertNext = true; // Capitalize the next character after a space
                titleCase.append(ch);
            } else if (convertNext) {
                titleCase.append(Character.toTitleCase(ch)); // Capitalize the character
                convertNext = false; // Reset the flag
            } else {
                titleCase.append(Character.toLowerCase(ch)); // Convert subsequent characters in a word to lowercase
            }
        }
		return titleCase.toString();
	}
	

}
