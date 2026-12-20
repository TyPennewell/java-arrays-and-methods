import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.File;

public class StudentGradebook {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub

		Scanner filein = new Scanner(new File("studentgradebook.txt")); //file scanner
		filein.nextLine();
		
		String[] Username = new String[42]; //Array for names
		int[][] scores = new int[42][5];  // 2D array
		
		for(int r = 0; r < Username.length; r++)
		{
			Username[r] = filein.next();
			for (int c = 0; c < scores[r].length; c++)
			{
				
				scores[r][c] = filein.nextInt();
			}
		}
		filein.close();
		
	TestScores(Username,scores);
	StudentAverages(Username, scores);
	HighestGrade(Username, scores);
		
		
	}

	public static void TestScores(String[] Username, int[][] scores )
	{
		for(int r = 0; r < scores.length; r++)
		{
			System.out.print(Username[r]+ "\t");
			for (int c = 0; c < scores[r].length; c++)
			{
				System.out.print(scores[r][c] + "\t");
			}
			System.out.println();
		}
		
		return;
		
	}
	public static void StudentAverages(String[] Username, int [][] scores)
	{
		for(int r = 0; r < scores.length; r++)
		{
			int sum = 0;
			for (int c = 0; c < scores[r].length; c++)
			{
				sum = sum + scores[r][c];
			}
			System.out.println(Username[r] + " Average: "+ sum/5.0);
		}
	}
	public static void HighestGrade(String[] Username, int[][] scores)
	{
		for(int c = 0; c < scores[0].length; c++)
		{
			int highest = scores[0][c];
			int topstudent = 0;
			for (int r = 1; r < scores.length; r++)
			{
				if(scores[r][c] > highest)
				{
					highest = scores[r][c];
					topstudent = r;
				}
			}
			System.out.println("Test " + (c+1) + ": " +highest + " (" + Username[topstudent] +") ");
		}
		
	}
}
