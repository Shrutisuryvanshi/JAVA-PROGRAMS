package Java;

class Animal {
	
	void sound() {
		System.out.println("Animal makes a sound");
	}
}
 class Dog extends Animal{
	void sound() {
		System.out.println("Dog barks");
	}
}
 class Cat extends Animal{
	void sound() {
		System.out.println("cat meow");
		
	}
}
 
class Cow extends Animal{
	void sound() {
		System.out.println("Cow moos");
	}
}
 public class Geeks{
	public static void main(String[] args) {
	     Animal a;
	     a=new Animal();
	     a.sound();
	     
		a=new Dog();
		a.sound();
		
		a=new Cat();
		a.sound();
		
		a=new Cow();
		a.sound();
		
	}		

	}


