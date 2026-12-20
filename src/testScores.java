import java.util.Scanner;

public class testScores {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner kb = new Scanner(System.in);
		
		System.out.println("How many Tests do you have? ");
		int Tests = kb.nextInt();
		
		int[] scores = new int[Tests];
		
		for(int i = 0; i < scores.length; i++)
		{
			System.out.println("Enter Test Score #" + (i+1) + " (Whole Numbers only): ");
			scores[i] = kb.nextInt();
		}
		findAverage(scores);
		
		System.out.println("How big of a curve would you like(Whole numbers only)? ");
		int curve = kb.nextInt();
		
		curveAverage(scores, curve);
		findAverage(scores);
	}
	public static void findAverage(int[] arr)
	{
		int sum = 0;
		
		for(int i = 0; i < arr.length; i++)
		{
			sum = sum + arr[i];
		}
		double average = (double) sum / arr.length;
		System.out.println("The Average Test Score was: "+ average);
	}

	public static void curveAverage(int[] arr, int points)
	{
		for(int i = 0; i < arr.length; i++)
		{
			arr[i] = arr[i]+points;
		}
	}
}
