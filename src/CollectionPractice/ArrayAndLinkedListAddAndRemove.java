package CollectionPractice;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class ArrayAndLinkedListAddAndRemove {

	public static void main(String[] args) {
		ArrayList<String> cars = new ArrayList<>();
		LinkedList<String> Fruits = new LinkedList<>();
		cars.add("Volvo");
		cars.add("BMW");
		cars.add("Ford");
		cars.add("Mazda");
		cars.add(1, "Maruti");
		System.out.println("Original car list=" + cars);

		ArrayList<String> UpdatedCars = new ArrayList<>();

		for (String car : cars) {
			if (!car.equals("Maruti")) {  //Will skip Maruti
				UpdatedCars.add(car);
			}
		}
		System.out.println("Updated Arraylist =" + UpdatedCars);
		UpdatedCars.add(0,"Maruti");
		UpdatedCars.add(3,"Honda");
		System.out.println("Final Arraylist =" + UpdatedCars);
		
		//LinkedList
		Fruits.add("Apple");
		Fruits.add("Banana");
		Fruits.add("Kiwi");
		Fruits.add(1, "Blueberry");
		System.out.println("Original Fruit list=" + Fruits);
		
		 Iterator<String> itr=Fruits.iterator();
		 while(itr.hasNext()) {
			String fruit =itr.next(); 
			if(fruit.equals("Kiwi")) {
				itr.remove();
			}
		 }
		 System.out.println("updated Fruit list=" + Fruits);
		 Fruits.add(0,"Orange");
		 System.out.println("Final Fruit list=" + Fruits);
	}
	
}
