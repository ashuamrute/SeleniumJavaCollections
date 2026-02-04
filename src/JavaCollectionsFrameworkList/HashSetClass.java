package JavaCollectionsFrameworkList;

import java.util.HashSet;

public class HashSetClass {

	public static void main(String[] args) {
		/* The Set interface is part of the Java Collections Framework and is used to store a collection of unique elements.
		Unlike a List, a Set does not allow duplicates, and it does not preserve the order of elements 
		(unless you're using TreeSet or LinkedHashSet).
				Common classes that implement Set:
				•	HashSet - fast and unordered
				•	TreeSet - sorted set
				•	LinkedHashSet - ordered by insertion
		Tip: Use a Set when you need to store unique values only.
				*/
		HashSet<String> cars = new HashSet<>();
		cars.add("Honda");
		cars.add("Hyundai");
		cars.add("Volvo");
		cars.add("Honda"); // duplicate
		cars.add("Mazda");
		System.out.println(cars);
		
		System.out.println(cars.contains("Mazda"));  // To check whether an element exists in a HashSet, use the contains()

		System.out.println(cars.size()); //return size of set
		
		cars.remove("Volvo");
		System.out.println(cars); // Removes the element from the set
		
		
		cars.clear();  //To remove all elements, use the clear() method
		System.out.println(cars);
		System.out.println(cars.size());
	}

}
