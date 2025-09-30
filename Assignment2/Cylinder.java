package Assignment2;
interface Operation {
	double PI = 3.142;
	
	void area();
	void volume();
}

class Circle implements Operation {
	double radius;
	
	Circle(double radius) {
		this.radius = radius;
	}
	
	public void area() {
		double area = PI * radius * radius;
		System.out.println("Area of Circle:"+area);
	}
	public void volume() {
		
		System.out.println("Volume of Circle: Not Applicable (0)");
	}
}

//Cylinder class implementing Operation
class Cylinder implements Operation {
	double radius, height;
	
	Cylinder(double radius, double height) {
		this.radius = radius;
		this.height = height;
		
	}
	
	public void area() {
		double area = 2 * PI * radius * (radius + height);
		System.out.println("Surface Area of Cylinder: " + area);
	}
	
	public void volume() {
		double volume = PI * radius * radius * height;
		System.out.println("Volume of Cylinder: " + volume);
	}
	

	public static void main(String[] args) {
		Circle circle = new Circle(5);
		circle.area();
		circle.volume();
		
		System.out.println();
		
		Cylinder cylinder = new Cylinder(3,7);
		cylinder.area();
	    cylinder.volume();
	}
}

		
	


