
package FlighTicket;
import java.util.Scanner;

public class FlightTicketDemo {

	
	public static boolean isValidClassType(char ticketType) {
		return  ticketType == 'f' || ticketType == 'F' ||
				ticketType == 'e' || ticketType == 'E' || 
				ticketType == 'b' || ticketType == 'B';
		
	}//isValid...
	
	public static void main(String args[]) {
		String passengerName;
		do {
		Scanner input = new Scanner(System.in);
		System.out.print("Enter your name: ");
		passengerName = input.nextLine();
		if (passengerName.equals("exit")) {
			System.out.println("Goodbye!..");
			break;}
		char classType;
		do {
			System.out.print("Enter your Ticket class ( 'E' , 'B' , 'F' ): ");
			classType =  input.next().toUpperCase().charAt(0);
			if (!isValidClassType(classType)) {
				System.out.println("Invaild class type, Try again...");
		}//if
		}//do
		while (!isValidClassType(classType));
		
		System.out.print("Enter the number of days before flight: ");
		int numOfdays = input.nextInt();
		
		FlightTicket t1 = new FlightTicket( passengerName , classType , numOfdays);
		
		System.out.println(t1.toString());
		
		} while(!passengerName.equals("exit"));
		
		
		
		
	}//main

}//class

