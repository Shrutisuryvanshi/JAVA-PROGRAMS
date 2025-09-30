package Java;

import Chapter.Student1;

public class Student {
	int rollno;
	String name;
    float percentage;
    Student(){
    	this.rollno=4210;
    	this.name="Shruti";
    	this.percentage=75;
    }
    Student(int rollno,String name,float percentage){
    	this.rollno=rollno;
    	this.name=name;
    	this.percentage=percentage;
           }

void display()
{
	System.out.println("The rollno of student is:"+this.rollno);
	System.out.println("The name of student is:"+this.name);
	System.out.println("The Prrcentage of student is:"+this.percentage);
}
public static void main(String[] args) {
	Student s1=new Student(4226,"Pratiksha",95);
	Student s2=new Student(4228,"Mukta",93);
	Student s3=new Student(4232,"Anushka",90);
	Student s4=new Student(4233,"Sakshi",85);
	Student s5=new Student(4227,"Monika",80);
	s1.display();
	s2.display();
	s3.display();
	s4.display();
	s5.display();
}

}



