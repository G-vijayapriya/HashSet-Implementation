
import java.time.LocalDate;
import java.time.DateTimeException;
import java.util.Iterator;
import java.util.Scanner;


public class Main {
	Scanner input = new Scanner(System.in);
	ApplicationForm a = new ApplicationForm();
	
	public static void main(String args[])  {
		
		
		Main main = new Main();
		Admin admin = new Admin("Admin","admin@123");
		
		int choice=0;
		do{
			boolean choicValidation = true;
			while(true) {
				try {
					System.out.print("====== By using HashSet ======\n\nApplication form -> hashSet\n\n1. Candidate Registration \n2. Review your status \n3. Admin dashboard\n4. Exit\n\nEnter your choice: ");
					choice = main.input.nextInt();
					choicValidation = false;
					break;
				}catch(Exception e) {
					System.out.println("Invalid choice.Please enter valid choice");
					main.input.nextLine();
					choicValidation = true;
					continue;
				}
			}
			
			switch(choice) {
			case 1:
				main.candidateRegister();
				break;
			case 2:
				main.input.nextLine();
				while(true) {
					System.out.print("Enter your email: ");
					String mail = main.input.nextLine();
					if(mail!="") {
						Candidates c = main.statusReviews(mail);
						if(c!=null) {
							System.out.println("Status: "+c.status);
						}
						else {
							System.out.println("Not found.");
						}
						break;
					}
					
				}
				break;
				
			case 3:
				main.input.nextLine();
				System.out.print("Enter admin name: ");
				String name = main.input.nextLine();
				System.out.print("Enter password: ");
				String pass = main.input.nextLine();
				
				if(name!=null && pass!=null && name.equals(admin.name)&& pass.equals(admin.password)) {
					main.adminMenu();
				}
				else {
					System.out.println("Invalid name and password.\n");
				}
				break;
			case 4:
				System.out.println("Exiting...");
				break;
			default:
				System.out.println("Invalid choice");
			}
		}while(choice!=4);
		
		
		
		
	}
	
	void candidateRegister() {
		input.nextLine();
		String name="";
		String dob="";
		Gender gender;
		String mail="";
		String qualification="";
		
		while(true) {
			System.out.print("Enter your name: ");
			name = input.nextLine();
			if(name.trim()=="") {
				System.out.println("Invalid please try again.");
				continue;
			}
			break;
		}
		while(true) {
			try {
				System.out.print("Enter DOB in the format(YYYY-MM-DD): ");
				dob=input.nextLine();
				LocalDate tdob= LocalDate.parse(dob);				
				break;
			
			}catch(DateTimeException e) {
				
				System.out.println("Invalid.Enter a valid date of birth.");
				continue;
			}
		}
		
		while(true) {
			System.out.print("Enter gender (M/F): ");
			String g = input.nextLine();
			if(g.length()>1) {
				System.out.println("Invalid please try again.");
				continue;
			}
			else if(g.equalsIgnoreCase("M")) {
				gender = Gender.MALE;
				break;
			}
			else if(g.equalsIgnoreCase("F")) {
				gender = Gender.FEMALE;
				break;
			}
			else {
				System.out.println("Invalid please try again.");
				continue;
			}
		}
		
		while(true) {
			System.out.print("Enter email: ");
			mail = input.nextLine().toLowerCase();
			if(mail.trim()=="" || !(mail.contains("@"))) {
				System.out.println("Invalid please try again.");
				continue;
			}
			break;
		}
		while(true) {
			System.out.print("Enter qualification: ");
			qualification = input.nextLine();
			if(qualification.trim()=="") {
				System.out.println("Invalid please try again.");
				continue;
			}
			break;
		}
		Candidates c = new Candidates(name,dob,gender,mail,qualification);
		if(a.candidates.contains(c)) {
			System.out.println("The user already exists.");
		}
		else { 
			a.addCandidate(c);
			System.out.println("Registered successfully!");
		}
		
	}
	
	Candidates statusReviews(String mail) {
		Iterator<Candidates> itr = a.candidates.iterator();
		while(itr.hasNext()) {
			Candidates c =   itr.next();
			if(c.mailId.equals(mail)) {
				return c;
			}
		}
		return null;
		
	}
	void adminMenu() {
		System.out.println("\nWelcome to admin dashboard!");
		int choice=0;
		do {
			System.out.print("\n1. Select the candidate\n2. View selected candidates\n3. Remove candidate\n4. Display all candidates\n5. Exit\n\nEnter your choice: ");
			while(true) {
				try {
					choice = input.nextInt();
					break;
					
				}catch(Exception e) {
					
					System.out.print("\nInvalid choice try again.\nEnter your choice: ");
					input.nextLine();
					continue;
				}
			}
			
			switch(choice) {
			case 1:
				input.nextLine();
				boolean check=a.pendingCandidates();
				if(!check) {
					break;
				}
				System.out.print("Enter candidate email: ");
				String mail = input.nextLine();
				Candidates c = a.searchCandidate(mail);
				if(c !=null) {
					c.status = "Approved";
					System.out.println(c.name+" is selected!");
				}
				else {
					System.out.println("Not found");
				}
				break;
			
			case 2:
				a.acceptedCandidates();
				break;
				
			case 3:
				input.nextLine();
				boolean candidateCheck = a.displayAll();
				if(!candidateCheck) {
					break;
				}
				System.out.print("Enter candidate email: ");
				String removeMail = input.nextLine();
				boolean removed = a.removeCandidate(removeMail);
				if(removed) {
					System.out.println("Candidate removed successfully!");
				}
				else {
					System.out.println("Not found");
				}
				
			case 4:
				a.displayAll();
				break;
			case 5:
				System.out.println("Exiting...");
				break;
			default:
				System.out.println("Invalid choice.");
				break;
				
			}
		}while(choice!=5);
	
	}
}

