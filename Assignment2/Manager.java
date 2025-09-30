//Assignment 2 Question no:3//
package Assignment2;

import java.util.*;

class Employee {
    int id;
    String name;
    float salary;
    Scanner sc = new Scanner(System.in);

    Employee() {
        this.id = 0;
        this.name = null;
        this.salary = 0;
    }

    public void accept() {
        System.out.print("Enter the id: ");
        id = sc.nextInt();
        sc.nextLine();
      System.out.print("Enter the name: ");
        name = sc.nextLine();
        System.out.print("Enter the salary: ");
        salary = sc.nextFloat();
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
    public void MaxSal() {
    	
    }
}

class Manager extends Employee {
    private int bonus;

    public void accept() {
        super.accept(); 
        System.out.print("Enter the bonus: ");
        bonus = sc.nextInt();
    }

    public void display() {
        super.display(); 
        System.out.println("Bonus: " + bonus);
    }



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many Managers: ");
        int n = sc.nextInt();
        Manager[] m = new Manager[n];//Array of object
//Accepting the details
        for (int i = 0; i < n; i++) {
            m[i] = new Manager(); 
            System.out.println("Enter the details of manager " + (i + 1) + ":");
            m[i].accept();
        }
//Displaying the display
        for (int i = 0; i < n; i++) {
            System.out.println("The details of manager " + (i + 1) + ":");
            m[i].display();
        }
    }
}