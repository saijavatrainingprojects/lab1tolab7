package lab3;

//Role-Based Access System
public class Role implements Access {

	public static void main(String[] args) {
		Role manager = new Manager();
		manager.accessResource("reports"); // Access granted
		manager.accessResource("confidential"); // Access denied
	}

	@Override
	public void accessResource(String resource) {
		// TODO Auto-generated method stub
		
	}

}

//Admin class to access anything
class Admin extends Role{
	@Override
	public void accessResource(String resource) {
		System.out.println("Access granted for "+resource);
		
	}
}

//Manager class to access only reports and team-data
class Manager extends Role{
	@Override
	public void accessResource(String resource) {
		if(resource=="reports" || resource=="team-data")
		{
			System.out.println("Access granted");
		}
		else
		{
			System.out.println("Access denied");
		}
		
	}
	
//Employee class to access team-data
class Employee extends Role{
	@Override
	public void accessResource(String resource) {
		if(resource=="Team-data")
		{
			System.out.println("Access granted");
		}
		else
		{
			System.out.println("Access denied");
		}
	}
}

//Guest role to access public-info only
class Guest extends Role{

	@Override
	public void accessResource(String resource) {
		if(resource=="public-info")
		{
			System.out.println("Access granted");
		}
		else
		{
			System.out.println("Access denied");
		}
		
	}
	
}

	

	
}