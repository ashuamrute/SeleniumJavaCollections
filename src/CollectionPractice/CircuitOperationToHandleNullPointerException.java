package CollectionPractice;

public class CircuitOperationToHandleNullPointerException {

	public static void main(String[] args) {
		String name = null; 
//	 if (name.equals("Ashish"))  // Without short-circuit: would throw NullPointerException
//	 { 							// With short-circuit: safe check
//		 System.out.println("Name is Ashish");
//	 }
		if (name != null && name.equals("Ashish")) {
			System.out.println("Name is Ashish");
		} else {
			System.out.println("Name is either null or not Ashish");
		}

	}
}
