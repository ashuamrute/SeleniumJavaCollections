package CollectionPractice;

public class AverageByLoop {

	public static void main(String[] args) {
		int[] arr = new int[] { 10, 20, 30, 40, 50, 60, 70, 80, 95, 102 };
		int avg;
		int sum = 0;
		for (int a : arr) {
			sum = a + sum;
		}
		avg = sum / arr.length;
		System.out.println("Average is: "+avg);
	}
	
	}
