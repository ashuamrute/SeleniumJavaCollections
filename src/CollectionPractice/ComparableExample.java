package CollectionPractice;

import java.util.*;

class ColdDrink implements Comparable<ColdDrink> {
    String drinkname;
    int rating;        
    int sugarContent;  
    String taste;

    ColdDrink(String drinkname, int rating, int sugarContent, String taste) {
        this.drinkname = drinkname;
        this.rating = rating;
        this.sugarContent = sugarContent;
        this.taste = taste;
    }

    // Natural ordering: by rating
    @Override
    public int compareTo(ColdDrink other) {
        return Integer.compare(this.rating, other.rating);
    }

    @Override
    public String toString() {
        return drinkname + " (Rating: " + rating + ", Sugar: " + sugarContent + "g, Taste: " + taste + ")";
    }
}

public class ComparableExample {
    public static void main(String[] args) {
        List<ColdDrink> drinks = new ArrayList<>();
        drinks.add(new ColdDrink("Coke", 4, 35, "Sweet"));
        drinks.add(new ColdDrink("Pepsi", 3, 30, "Sweet"));
        drinks.add(new ColdDrink("Sprite", 5, 28, "Refreshing"));

        Collections.sort(drinks); // uses Comparable
        System.out.println("Sorted by rating (Comparable): " + drinks);
        
     // Comparator for sugar content 
        Comparator<ColdDrink> sugarComparator = (d1, d2) -> Integer.compare(d1.sugarContent, d2.sugarContent); 
        // Comparator for taste (alphabetical) 
        Comparator<ColdDrink> tasteComparator = (d1, d2) -> d1.taste.compareTo(d2.taste); 
        Collections.sort(drinks, sugarComparator);
        System.out.println("Sorted by sugar content (Comparator): " + drinks); 
        Collections.sort(drinks, tasteComparator);
        System.out.println("Sorted by taste (Comparator): " + drinks);
    }
}

