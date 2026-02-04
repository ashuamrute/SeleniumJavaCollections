package JavaCollectionsFrameworkList;

import java.util.TreeMap;

public class TreeMapClass {

	public static void main(String[] args) {
		// A TreeMap is a collection that stores key/value pairs in sorted order by key.
		//Unlike HashMap, which does not maintain order, TreeMap keeps its keys sorted.
		TreeMap<String, String> capitalCities = new TreeMap<>();
	    capitalCities.put("England", "London");
	    capitalCities.put("India", "New Dehli");
	    capitalCities.put("Austria", "Wien");
	    capitalCities.put("Norway", "Oslo");
	    capitalCities.put("Norway", "Oslo"); // Duplicate
	    capitalCities.put("USA", "Washington DC");

	    System.out.println(capitalCities); //{Austria=Wien, England=London, India=New Dehli, Norway=Oslo, USA=Washington DC}

	    capitalCities.get("India");
	    System.out.println(capitalCities.get("India")); //New Dehli

	    System.out.println(capitalCities.remove("USA")); //Washington DC
	    
	    capitalCities.clear();
	    System.out.println(capitalCities); // empty map
	}

}
