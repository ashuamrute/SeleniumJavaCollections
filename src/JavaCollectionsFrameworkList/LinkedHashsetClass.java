package JavaCollectionsFrameworkList;

import java.util.LinkedHashSet;

public class LinkedHashsetClass {

	public static void main(String[] args) {
		// A LinkedHashSet is a collection that stores unique elements and remembers the order they were added.
		LinkedHashSet<String> cars = new LinkedHashSet<>();
		cars.add("Honda");
		cars.add("Hyundai");
		cars.add("BMW");
		cars.add("Honda");
		
		System.out.println(cars);  //[Honda, Hyundai, BMW]
		
		System.out.println(cars.contains("BMW")); // to check existence 
		
		cars.remove("BMW");
		System.out.println(cars); //[Honda, Hyundai]
		
		System.out.println(cars.getFirst());
		System.out.println(cars.getLast());
		System.out.println(cars.removeFirst());

	}

}
