package JavaCollectionsFrameworkList;

import java.util.TreeSet;

public class TreeSetClass {

	//A TreeSet is a collection that stores unique elements in sorted order.
	public static void main(String[] args) {
		TreeSet<String> cars = new TreeSet<>();
		cars.add("Volvo");
	    cars.add("BMW");
	    cars.add("Ford");
	    cars.add("BMW");  // Duplicate
	    cars.add("Mazda");
	    
	    System.out.println(cars);  //[BMW, Ford, Mazda, Volvo]
	    
		cars.contains("Ford");   // Use contains() to check if an element exists:
		System.out.println(cars.contains("Ford"));  //true
		
		cars.remove("BMW");  // to remove element from set
		System.out.println(cars);  //[Ford, Mazda, Volvo]
		
	}

}
