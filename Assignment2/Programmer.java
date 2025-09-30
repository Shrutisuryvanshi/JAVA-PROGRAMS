package Assignment2;
class Employe{
	String name;
	float salary;
	Employe(String name,float salary){
		this.name=name;
		this.salary=salary;
		
}
	void display() {
		System.out.println("The name of the employee is:"+name);
		System.out.println("the salary of employee is:"+salary);
	}
}



class Developer extends Employe{
	String Projectname;
	
	Developer(String name,float salary,String Projectname){
		super(name,salary);
		this.Projectname=Projectname;
	}
	void display() {
		super.display();
		System.out.println("The project name  is:"+Projectname);
		
	}
	
}
public class Programmer extends Developer{
	String Proglanguage;
	Programmer(String name,float salary,String Projectname,String Proglanguage){
		super(name,salary,Projectname);
		this. Proglanguage= Proglanguage;
	}
	void display() {
		System.out.println("The programming language is:"+Proglanguage);
		
	}
	


	public static void main(String[] args) {
		Employe e=new Employe("Priya",12656878);
		e.display();
		Developer D=new Developer("preeta",567567,"Voting");
		D.display();
		Programmer P=new Programmer("preeta",567567,"Voting","JAVA");
		P.display();

	}

}