package JavaCollectionsFrameworkList;

import java.util.ArrayList;

public class LoopThroughanArrayList {

	public static void main(String[] args) {
		ArrayList<String> cars = new ArrayList<String>();
		cars.add("Volvo");
		cars.add("BMW");
		cars.add("Ford");
		cars.add("Mazda");
//		for (int i = 0; i < cars.size(); i++) {
//			System.out.println(cars.get(i));
//
//		}
		// for each loop
		
		for(String car:cars) {
			System.out.println(car);
		}
		
		ArrayList<Integer> myNumbers = new ArrayList<Integer>();
	    myNumbers.add(10);
	    myNumbers.add(15);
	    myNumbers.add(20);
	    myNumbers.add(25);
	    for (int i : myNumbers) {
	      System.out.println(i);
	    }
	}
}
