package Java;

public class Constructor {
	
	Constructor(){
		System.out.println("hello");
		int a=10;
		int b=34;
		int result1;
		result1=a+b;
		System.out.println(result1);
		
		
	}
	
	Constructor(int x,int y){
		int result;
		result=x+y;
		System.out.println(result);
	}
	

	public static void main(String[] args) {
		
		Constructor d=new Constructor();
        Constructor c=new Constructor(3,4);
		
	}

}
