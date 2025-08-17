package prioritypack;

import org.testng.annotations.Test;

public class Priority {

	@Test (priority=1)
	public void students()
	{
		 
		String name="sagunthala";
		int id=01;
		{
			System.out.println(id);
			System.out.println(name);
		}
	}

	@Test (priority=2, enabled=false)
	public void teachers()
	{
		 
		String name="sagunthala";
		int id=02;
		{
			System.out.println(id);
			System.out.println(name);
		}
}
}
