package Utility;
import Utility.CapitalString;
public class Person {
	
	private String name;
	    private String city;

	    public Person(String name, String city) {
	        // Capitalize the name using CapitalString from utility package
	        this.name = CapitalString.capitalizeFirstLetter(name);
	        this.city = CapitalString.capitalizeFirstLetter(city);
	    }

	    public void display() {
	        System.out.println("Name: " + name);
	        System.out.println("City: " + city);
	    }

	    public static void main(String[] args) {
	        Person person = new Person("shruti", "wagholi");
	        person.display();
	    }
	}



