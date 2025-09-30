package Java;
import java.util.Scanner;

public class Array2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
        int n = s.nextInt(), a[] = new int[n];
        for (int i = 0; i < n; i++) a[i] = s.nextInt();
        for (int i = n - 1; i >= 0; i--)
        	System.out.print(a[i] + " ");
        s.close();

	}

}
