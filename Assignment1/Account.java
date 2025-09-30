package Assignment1;

import java.util.Scanner;



public class Account {
	int accno;
	String accname;
	float balance;
	Scanner sc = new Scanner(System.in);
	
	void input() {
		System.out.print("Enter account number:");
		accno = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter account name:");
		accname = sc.nextLine();
		System.out.print("Enter balance:");
		balance = sc.nextFloat();
	}
	
	void display() {
		System.out.println("account number:" +accno);
		System.out.println("account name  :"   +accname);
		System.out.println("balance       :"  +balance);
	}
	
	
	static void sortAccount(Account a[], int n) { 
		for (int i = 0; i < n - 1; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				if (a[j].balance > a[j + 1].balance) {
					
					Account  temp = a[j];
					a[j] = a[j+1];
					a[j+1] = temp;
				}
			}
		}
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("How many accounts? ");
		int n = sc.nextInt();
		
		Account a[] = new Account[n];
		for (int i = 0; i < n; i++) {
			a[i] = new Account();
			System.out.println("\nEnter details for account " + (i + 1));
			a[i].input();
		}
		
		sortAccount(a,n);
		
		System.out.println("\nAccounts sorted by balance:");
		for (int i = 0; i < n; i++) {
			a[i].display();
		}
	}
}
					
					
				
			
		
		