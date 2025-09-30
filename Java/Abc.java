package Java;

class Employee1{
	int emp_id;
	String emp_name;
	void emp(int a,String x) 
	{
		System.out.println("employee id is:"+a);
		System.out.println("employee name is:"+x);
		
		
	}
}
class Full_time extends Employee{
    int sal;
	void ft( int  b) {
		
		System.out.println("employee salary is:"+b);
	}
}

public class Abc  {
	
	

	public static void main(String[] args) {
		 Employee e;
		 e=new  Employee();
		 e.emp(2,"sita");
		 
		// e=new Full_time();
		// e.ft(5);
		 

	}

}
