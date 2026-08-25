package thread_project;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int choice = 0;
		while(choice!=5) {
		System.out.println("1. Create");
		System.out.println("2. Read");
		System.out.println("3. Update");
		System.out.println("4. Delete");
		System.out.println("5. Exit");
		
		System.out.println("Enter choice: ");
		choice = scan.nextInt();
		
	     switch(choice) {
	     case 1: {
			System.out.println("Enter name: ");
			String name = scan.next();
			System.out.println("Enter department: ");
			String department = scan.next();
			System.out.println("Enter salary: ");
			int salary = scan.nextInt();
			ThreadOperation t = new ThreadOperation(choice, 0, name,department, salary);
			t.start();
			joinThread(t);
			break;
	     }	
	     case 2: {
			ThreadOperation t = new ThreadOperation(choice, 0, "", "", 0);
			t.start();
			joinThread(t);
			break;
	     }	
	     case 3: {
			System.out.println("Enter ID: ");
			int id = scan.nextInt();
			System.out.println("Enter new salary: ");
			int salary = scan.nextInt();
			ThreadOperation t = new ThreadOperation(choice, id, "", "", salary);
			t.start();
			joinThread(t);
			break;
	     }
	     case 4: {
			System.out.println("Enter ID: ");
			int id = scan.nextInt();
			ThreadOperation t = new ThreadOperation(choice, id, "", "", 0);
			t.start();
			joinThread(t);
			break;
	     }
		case 5: {
				System.out.println("Existing Program...");
				break;
	     }	
		default:
			System.out.println("Invalid choice");
			break;
		}
	}
	}
		private static void joinThread(ThreadOperation t) {
			try {
				t.join();
			} catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
  }



