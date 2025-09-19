package lab2;

import java.io.File;

public class RecursiveandIterativeProblems {

	public static void main(String[] args) {
		//(A) Directory Depth Finder
		// Example usage: Replace with your desired directory path
        String rootDirectory = "/home/user/docs"; 
        //Recursive
        int depthRecursive = DirectoryDepthFinder.calculateMaxDepthRecursive(rootDirectory,0,0);

        if (depthRecursive != -1) {
            System.out.println("Maximum depth of the directory: " + depthRecursive);
        } else {
            System.out.println("Invalid directory path or not a directory.");
        }
        
        //Iterative
        int depthIterative = DirectoryDepthFinder.calculateMaxDepthIterative(rootDirectory);

        if (depthIterative != -1) {
            System.out.println("Maximum depth of the directory: " + depthIterative);
        } else {
            System.out.println("Invalid directory path or not a directory.");
        }
        
        //(B) Word Occurrence Counter (Case-Insensitive Search)
        int count;
        String paragraph="Java is an OOPs concept. java powerful one";
        String word="java";
        //Iterative
        count=WordOccurrence.wordOccurrenceUsingloops(paragraph, word);
        System.out.println("Word occurrence using loops are:"+count);
        //Recursive
        String[] s=paragraph.split("\\W+");
        count=WordOccurrence.wordOccurrenceUsingRec(s, word,0);
        System.out.println("Word occurrence using loops are:"+count);
        //Enhanced
        count=WordOccurrence.wordOccurrenceUsingEnh(paragraph, word);
        System.out.println("Word occurrence using loops are:"+count);
        
        //(C) Customer Queue Simulation (Stop at VIP)
        //Iterative
        int[] customerIds= {101,102,103,99};
        System.out.println("Processing using Loops");
        QueueSimulation.processArrayusingLoops(customerIds, 99);
        //Recursive
        System.out.println("Processing using Recursion");
        QueueSimulation.processArrayUsingRec(customerIds, 99,0);
        
        //(D) Nested Structure Sum
        Object[] data= {1,new Object[] {2,new Object[] {3,4}},5};
        int sum;
        //Recursive
        sum=NestedStructureSum.sumRecursive(data);
        System.out.println("Recursive sum:"+sum);
        //Iterative
        sum=NestedStructureSum.sumIterative(data);
        System.out.println("Iteravtive sum:"+sum);
        
        
        		
        
    }

	

}
