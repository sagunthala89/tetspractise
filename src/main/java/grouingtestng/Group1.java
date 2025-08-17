package grouingtestng;

import org.testng.annotations.Test;

public class Group1 {
	
@Test (groups="number1")
	public void addtion()
	{
		int a=10;
		int b=20;
		int c=a+b;
		{
			System.out.println(c);
		}
	}
@Test (groups="number2")
		public void subraction()
		{
			int a=70;
			int b=20;
			int c=a-b;
			{
				System.out.println(c);
			}
	}

}
