package JavaCollectionsFrameworkList;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorInterface {

	public static void main(String[] args) {
		// Make a collection
	    ArrayList<String> cars = new ArrayList<String>();
	    cars.add("Volvo");
	    cars.add("BMW");
	    cars.add("Ford");
	    cars.add("Mazda");

	    // Get the iterator
	    Iterator<String> it = cars.iterator();

	    // Print the first item
//	    System.out.println(it.next());
	    
	 // Print the Second item
//	    System.out.println(it.next());
	    
	 // Loop through a collection
//	    while(it.hasNext()) {
//	      System.out.println(it.next());
//	    }
	    
	    while (it.hasNext()) { 
	    	String car = it.next(); 
	    	if (car.equals("BMW")) {
	    		it.remove(); // removes the current element 
	    	}
	    }
	    System.out.println(cars);
	    
	}

}
