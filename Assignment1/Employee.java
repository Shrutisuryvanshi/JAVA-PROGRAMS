package Assignment1;

import java.util.Scanner;



public class Employee {
	String name;
	float salary;
	Scanner sc=new Scanner(System.in);
	public void input() {
		System.out.println("Enter the name:");
		name=sc.nextLine();
		System.out.println("Enter the salary:");
		salary=sc.nextFloat();
	}
	public void display() {
		System.out.println("The name employee is:"+name);
		System.out.println("The salary of employee is:"+salary);
	}
	public static void main(String[] args) {
		Employee E[]=new Employee[5];
		for(int i=0;i<2;i++) {
			E[i]=new Employee();
			System.out.println("Enter the details for the employee:"+(i+1));
			E[i].input();
			}
		for(int i=0;i<2;i++) {
			System.out.println("The details of employee"+(i+1));
			E[i].display();
		}}}
		
		
	


