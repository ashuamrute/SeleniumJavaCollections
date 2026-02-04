package JavaCollectionsFrameworkList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortArrayList {

	public static void main(String[] args) {
//		List<String> cars = new ArrayList<>();  //Sometimes you will see both List and ArrayList in Java code
		ArrayList<String> cars = new ArrayList<>();
		cars.add("Suzuki");
		cars.add("Volvo");
		cars.add("BMW");
		cars.add("Ford");
		cars.add("Mazda");
		
		Collections.sort(cars); //Ascending order
		System.out.println(cars);
		
		Collections.sort(cars, Collections.reverseOrder()); //Descending order
		System.out.println(cars);
		
		// for each loop
		for(String car:cars) {
			System.out.println(car);
		}

		}

}
