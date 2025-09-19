package lab2;

//(B) Word Occurrence Counter (Case-Insensitive Search)
public class WordOccurrence {
	  //Iterative
 public static int wordOccurrenceUsingloops(String paragraph,String word)
 {
	 String[] words=paragraph.split("\\W+");
	 int count=0;
	 
	 for(String s:words)
	 {
		 if(s.equalsIgnoreCase(word)) {
			 count++;
		 }
	 }
	 return count;
 }
 //Recursive
 public static int wordOccurrenceUsingRec(String[] words,String word,int index)
 {
	 if(index==words.length)
	 {
		 return 0;
	 }
	 int count=words[index].equalsIgnoreCase(word)?1:0;
	 return count+wordOccurrenceUsingRec(words, word,index+1);
 }
 
 public static int wordOccurrenceUsingEnh(String paragraph,String word)
 {
	 String[] words=paragraph.split("\\W+");
	 int count=0;
	 for(String s:words)
	 {
		 count+=switch(s.toLowerCase()) {
		 case "java" ->word.equalsIgnoreCase("java")?1:0;
		 default -> 0;
		 };
		 
		 }
	 return count;
	 }
 
 
}
