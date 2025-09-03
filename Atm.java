import java.util.Scanner;

public class Atm {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("--------Welcome to SBI---------");
		System.out.println("Enter Account Holder Name");
		String accholdername =s.next();
		int cardnum = 1234567;
		int accnum = 145632335;
		int pin = 2310;
		double mainbalance=0;
		boolean status=true;

		while(status) {
			System.out.println("Enter the card number");
			int card =s.nextInt();
			if(cardnum ==card) {
				System.out.println("Select options");
				System.out.println("Press 1 for Account Details");
				System.out.println("Press 2 for Deposits");
				System.out.println("Press 3 for Withdraw");
				System.out.println("Press 4 for Balance check");
				System.out.println("Press 5 for Change pin");
				System.out.println("press 6 for exit");
				System.out.println("Enter your choice");
				int choice = s.nextInt();
				switch(choice) {
				case 1:{
					System.out.println("Account holder name is : "+accholdername);
					System.out.println("Account number : "+accnum);
					System.out.println("Avalibale balance : "+mainbalance);
				}
				break;
				case 2:{
					System.out.println("Enter amount for deposit");
					int amount =s.nextInt();
					mainbalance+=amount;
					System.out.println(amount+" is successfully credited");
					System.out.println("Total balance in your account is: "+mainbalance);
				}break;
				case 3:{
					System.out.println("Enter amount for withdraw");
					int amount =s.nextInt();
					if(amount<mainbalance) {
						int i=0;
						while(i<3) {
							System.out.println("Enter the pin");
							int userpin =s.nextInt();
							if(pin==userpin) {
								mainbalance-=amount;
								System.out.println(amount+" is successfully debited");
								System.out.println("Total balance in your account is: "+mainbalance);
								i=3;
							}
							else {
								System.out.println("Incorect pin");
								i++;
								if(i==3)
									System.out.println("Start from begining");
							}
						}
					}
					else {
						System.out.println("Insufficent balance please check your balance");
					}

				}break;
				case 4:{
					System.out.println("Total balance in your account is: "+mainbalance);
				}break;
				case 5:{
					System.out.println("select option");
					System.out.println("press 1 for forgot pin");
					System.out.println("press 2 for Reset pin");
					int opt = s.nextInt();
					switch(opt) {
					case 1:{
						System.out.println("Enter your name");
						String uname =s.next();
						System.out.println("Enter your accnum");
						int uaccnum=s.nextInt();
						if(accholdername.equals(uname) && accnum==uaccnum) {
							System.out.println("Enter new pin");
							pin=s.nextInt();
						}
						else
							System.out.println("Incorrect details");
					} break;
					case 2: {
						System.out.println("Enter your old pin");
						int p=s.nextInt();
						if(pin==p) {
							System.out.println("Enter new pin");
							pin=s.nextInt();
						}
						else
							System.out.println("Incorrect Pin details");

					}
					default : System.out.println("invalid Option");
					}
				}break;
				case 6:{
					System.exit(0);
				}
				default :{
					System.out.println("Invalid Input");
				}

				}
			}
			else {
				System.out.println("Incorrect card number");
			}


		}
	}
}
