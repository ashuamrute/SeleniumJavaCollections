package JavaCollectionsFrameworkList;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ArrayListClass {

	public static void main(String[] args) {
//		An ArrayList is like a resizable array.
//		It is part of the java.util package and implements the List interface.
//		The difference between a built-in array and an ArrayList in Java, 
//		is that the size of an array cannot be modified (if you want to add or remove elements to/from an array, 
//		you have to create a new one). While elements can be added and removed from an ArrayList whenever you want.
		
		
//		Collection<String> cars2 = new ArrayList<String>();   // We can declare like this 
//		List<String> cars1 = new ArrayList<String>();		// We can declare like this 
		ArrayList<String> cars = new ArrayList<String>();
	    cars.add("Volvo");
	    cars.add("BMW");
	    cars.add("Ford");
	    cars.add("Mazda");
	    cars.add(1,"Maruti");
	    System.out.println(cars);
	    
	    cars.add(0,"Huyndai"); // Add new car
	    System.out.println(cars);
	    
	    cars.get(0);  // Get the first element
	    System.out.println(cars.get(0));
	    
	    cars.set(0, "Opel"); //To modify an element, use the set() method and refer to the index number:
	    System.out.println(cars);
	    
	    cars.remove(0);  //To remove an element, use the remove() method and refer to the index number:
	    System.out.println(cars);
	    
	    cars.size(); //To find out how many elements an ArrayList have, use the size method:
	    System.out.println(cars.size());
	    
	    cars.clear(); // To remove all the elements in the ArrayList, use the clear() method:
	    System.out.println(cars.size());
	    System.out.println(cars);
	    
	    
	}
	

}
 