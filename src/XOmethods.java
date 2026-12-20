
public class XOmethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		System.out.println("The random character that will be printed is: ");
//		System.out.print(XO());
//		System.out.println("");
//		System.out.println("The array is: ");
//		char[]Test = fillXO(4);
//		printArray(Test);
//		System.out.println("All X's is? " + allX(Test));
//		System.out.println("All O's is? " + allO(Test));
		
		char[]Test = fillXO(4);
		printArray(Test);
		int count=1;
		
		while(!allX(Test) && !allO(Test))
		{
			Test = fillXO(4);
			printArray(Test);
			count++;
	
		}
		if(allX(Test))
		{
			System.out.println("All X's found.");
		}
		else
		{
			System.out.println("All O's found.");
		}
		
		System.out.print("it took " +count+ " tries to get all the same");
		
	}

	public static char XO()
	{
		
		int num = (int)(Math.random()*2);//this will create a random number thats either equal to 0 or less than 2
		
		if(num == 0)
		{
			return 'X';
		}
		else
		{
			return 'O';
		}
		
	}
	public static char[] fillXO(int size)
	{
	
		char[] arrcharacters = new char[size];
	
		for(int i = 0; i<arrcharacters.length; i++)
		{
			arrcharacters[i] = XO();
		}
		
		return arrcharacters;
		
	}
	
	public static void printArray(char[] arrcharacters)
	{
		System.out.println(arrcharacters);
		return;
	}
	
	public static boolean allX(char[] arrcharacters)
	{

		for(int i = 0; i<arrcharacters.length; i++)
		{
			if(arrcharacters[i] == 'O')
			{
			return false;
			}
		}
	   return true;
	}		
	
	
	
	public static boolean allO(char[] arrcharacters)
	{
		for(int i = 0; i<arrcharacters.length; i++)
		 {
			if(arrcharacters[i] == 'X')
			{
				return false;
			}
	
		 }
		return true;
	}
	
	
}

	
