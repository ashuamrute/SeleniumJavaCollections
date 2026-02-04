package JavaCollectionsFrameworkList;

import java.util.LinkedHashMap;

public class LinkedHasMapClass {

	public static void main(String[] args) {
		// A LinkedHashMap stores keys and values, and keeps them in the same order you put them in.
		LinkedHashMap<String, String> capitalCities = new LinkedHashMap<>();

	    capitalCities.put("England", "London");
	    capitalCities.put("India", "New Dehli");
	    capitalCities.put("Austria", "Wien");
	    capitalCities.put("Norway", "Oslo");
	    capitalCities.put("Norway", "Oslo"); // Duplicate
	    capitalCities.put("USA", "Washington DC");

	    System.out.println(capitalCities); // As per insertion order {England=London, India=New Dehli, Austria=Wien, Norway=Oslo, USA=Washington DC}

	    System.out.println(capitalCities.get("India")); // New Dehli
	    
	    System.out.println(capitalCities.remove("USA")); //Washington DC
	    
	    capitalCities.clear();
	    System.out.println(capitalCities); // Empty map
	}

}
