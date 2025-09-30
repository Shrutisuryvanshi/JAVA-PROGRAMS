package Java;
import java.util.*;

public class Leap {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
				int year=sc.nextInt();
				if((year%100!=0)&&(year%400==0)||(year%4==0))
				{
					System.out.println(year+" is leap year");
				}
				else
				{
					System.out.println(year+ "is not leap year");
				}
 }
}
