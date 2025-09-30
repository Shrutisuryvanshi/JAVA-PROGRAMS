package Java;

public class B {
	int xb = 40;
	public void M2() {
		System.out.println("I am in M2 of class B");
	}
		public void M3() {
			System.out.println("I am in M3 of class B");
		}
		public void M4() {
			this.M2();
		}
		public static void main(String[] args) {
			new B().M4();
		}
	}
		
	
	
	

