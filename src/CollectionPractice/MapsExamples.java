package CollectionPractice;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapsExamples {

	public static void main(String[] args) {
		HashMap<String, String> capitalCities = new HashMap<>();
		// Add keys and values (Country, City)
		capitalCities.put("England", "London");
		capitalCities.put("India", "New Dehli");
		capitalCities.put("Norway", "Oslo");
		capitalCities.put("Austria", "Wien");
		capitalCities.put("Norway", "Oslo"); // Duplicate
		capitalCities.put("USA", "Washington DC");
		
		System.out.println(capitalCities);
		System.out.println(capitalCities.get("England")); // London
		
		for(String country:capitalCities.keySet()) {
			System.out.println(country +"="+ capitalCities.get(country));
		}
		System.out.println("*************************");

		LinkedHashMap<String, Integer> Students = new LinkedHashMap<>();
		Students.put("Ramesh", 3);
		Students.put("John", 2);
		Students.put("Naresh", 5);
		Students.put("Austin", 6);
		Students.put("Ramesh", 4); // overwritten 
		Students.put("Usha", 1);
		System.out.println(Students);
		System.out.println(Students.get("Ramesh"));
	
		for(String name:Students.keySet()) {
			System.out.println(name +":"+ Students.get(name));
		}
		System.out.println("*************************");
		
		
		TreeMap<String, String> capitals = new TreeMap<>();
		capitals.put("England", "London");
		capitals.put("India", "New Dehli");
		capitals.put("Austria", "Wien");
		capitals.put("Norway", "Oslo");
		capitals.put("Norway", "Oslo"); // Duplicate
		capitals.put("USA", "Washington DC");
		System.out.println(capitals);
		System.out.println(capitals.get("India"));
		System.out.println("*************************");
		for(Map.Entry<String, String> map : capitals.entrySet()) {
			System.out.println(map.getKey()+":"+ map.getValue());
		}
	}

}
