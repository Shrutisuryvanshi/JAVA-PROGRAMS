package Java;

public class ArrayAddition {

	public static void main(String[] args) {
		int a[]= {1,2,3,4};
		int sum=0;
		int i;
		for(i=0;i<a.length;i++) {
			sum=sum+a[i];
		}
		System.out.println("The addition of array is:"+sum);
		}

	}


