package CollectionPractice;

import java.util.ArrayList;

public class ReverseArrayList {

	public static void main(String[] args) {
		ArrayList<String> cars = new ArrayList<>();
		ArrayList<String> Reversecars = new ArrayList<>();
		cars.add("Volvo");
		cars.add("BMW");
		cars.add("Ford");
		cars.add("Mazda");
		cars.add(1, "Maruti");
		System.out.println("Original car list=" + cars);

		for (int i=cars.size()-1; i>=0; i--) {
			Reversecars.add(cars.get(i));
		}
		System.out.println("Reverse car list=" + Reversecars);
	}

}
