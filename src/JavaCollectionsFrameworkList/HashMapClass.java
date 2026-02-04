package JavaCollectionsFrameworkList;

import java.util.HashMap;

public class HashMapClass {

	public static void main(String[] args) {
		// A HashMap stores items in key/value pairs, where each key maps to a specific
		// value.
		// A HashMap can store many different combinations, such as:
		// String keys and Integer values
		// String keys and String values
		HashMap<String, String> capitalCities = new HashMap<>();

		// Add keys and values (Country, City)
		capitalCities.put("England", "London");
		capitalCities.put("India", "New Dehli");
		capitalCities.put("Norway", "Oslo");
		capitalCities.put("Austria", "Wien");
		capitalCities.put("Norway", "Oslo"); // Duplicate
		capitalCities.put("USA", "Washington DC");

		System.out.println(capitalCities);// {Austria=Wien, USA=Washington DC, Norway=Oslo, England=London, India=New
											// Dehli}

		System.out.println(capitalCities.keySet()); // [Austria, USA, Norway, England, India] return only keys

		System.out.println(capitalCities.values()); // [Wien, Washington DC, Oslo, London, New Dehli]

		System.out.println(capitalCities.containsKey("India")); // true

		System.out.println(capitalCities.containsValue("Oslo")); // true

		capitalCities.get("England"); // To access a value in the HashMap, use the get() method and refer to its key:
		System.out.println(capitalCities.get("England")); // London

		capitalCities.remove("USA");
		System.out.println(capitalCities); // {Austria=Wien, Norway=Oslo, England=London, India=New Dehli}

		capitalCities.clear();
		System.out.println(capitalCities); // to clear the map
	}

}
