package JavaCollectionsFrameworkList;

public class AverageByLoop {

	public static void main(String[] args) {
		int[] arr = new int[] { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
		int avg = 0;
		int sum = 0;
		for (int a : arr) {
			sum = a + sum;
		}
		avg = sum / arr.length;
		System.out.println(avg);
	}

}
