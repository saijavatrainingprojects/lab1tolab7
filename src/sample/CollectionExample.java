package sample;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;

public class CollectionExample {
	public void arrayListSample()
	{
		// create ArrayList
		 ArrayList<String> languages = new ArrayList<>();
		 // Add elements to ArrayList
		  languages.add("Java");
		  languages.add("Python");
		  languages.add("Swift");
		  System.out.println("ArrayList: " + languages);
		  // get the element from the arraylist
		    String str = languages.get(1);
		    System.out.print("Element at index 1: " + str);
		 // change the element of the array list
		    languages.set(2, "JavaScript");
		    System.out.println("Modified ArrayList: " + languages);
	}
	public void linkedListSample()
	{
		// create linkedlist
	    LinkedList<String> animals = new LinkedList<>();

	    // Add elements to LinkedList
	    animals.add("Dog");
	    animals.add("Cat");
	    animals.add("Cow");
	    System.out.println("LinkedList: " + animals);
	    // get the element from the linked list
	    String str = animals.get(1);
	    System.out.print("Element at index 1: " + str);
	    // change elements at index 3
	    animals.set(3, "Kotlin");
	    System.out.println("Updated LinkedList: " + animals);
	 // remove elements from index 1
	    String str1 = animals.remove(1);
	    System.out.println("Removed Element: " + str1);

	    System.out.println("Updated LinkedList: " + animals);
	}
	public void hashSetSample()
	{
		 HashSet<String> cars = new HashSet<String>();
		    cars.add("Volvo");
		    cars.add("BMW");
		    cars.add("Ford");
		    cars.add("BMW");  // Duplicate
		    cars.add("Mazda");
		    System.out.println(cars);
	}
   
}
