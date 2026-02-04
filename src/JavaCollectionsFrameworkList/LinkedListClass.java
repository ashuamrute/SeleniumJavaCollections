package JavaCollectionsFrameworkList;

import java.util.LinkedList;

public class LinkedListClass {
	public static void main (String [] args) {
		/* The LinkedList class has the same methods as ArrayList because both follow the List interface. 
		 This means you can add, change, remove, or clear elements in a LinkedList just like you would with an ArrayList.
		 */
	LinkedList<String> cars = new LinkedList<>();
	cars.add("Suzuki");
	cars.add("Volvo");
	cars.add("Huyndai");
	System.out.println(cars);
	
	cars.addFirst("Mazda");  // Adds an element to the beginning of the list
	System.out.println(cars);
	
	cars.addLast("Jeep");
	System.out.println(cars);  //Add an element to the end of the list
	
	cars.getFirst();  // Get the element at the beginning of the list
	System.out.println(cars.getFirst());
	
	cars.getLast();  // 	Get the element at the end of the list
	System.out.println(cars.getLast());
	
	
	cars.removeFirst();	//Remove an element from the beginning of the list	
	System.out.println(cars);
	
	cars.removeLast();	//Remove an element from the end of the list
	System.out.println(cars);
	}
}
