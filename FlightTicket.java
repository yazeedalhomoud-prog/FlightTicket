package FlighTicket;

import java.util.Scanner;

public class FlightTicket {
	private static int nemOfTickets;
	private String passengerName;
	private String ticketID;
	private char classType;
	private int daysBeforeFlight;
	
	
	public FlightTicket() {}
	
	public FlightTicket (String passengerName, char classType , int daysBeforeFlight )
		{
		this.passengerName = passengerName;
		this.classType = classType;
		this.daysBeforeFlight = daysBeforeFlight;
		this.ticketID = genarateTicketID();
		nemOfTickets++;
		}//FlightTicket
	
	
	private String genarateTicketID() 
	{
		String className = "";
		if (classType == 'e' || classType == 'E') { 
			className = "EC";
			}//if
		else if (classType == 'b' || classType == 'B') {
			className = "BU";
			}//else if1
		else if (classType == 'f' || classType == 'F') {
			className = "FI";
			}//else if2
		
		String lastTwoletters = "";
		if (passengerName.length() >= 2) {
			lastTwoletters = passengerName.substring(passengerName.length() - 2).toUpperCase();
			}//if
		else if (passengerName.length() == 1) {
			lastTwoletters = passengerName.toUpperCase();
			}// else if
		else
			lastTwoletters = "";
		
		return className + lastTwoletters + nemOfTickets;
		
	}//genarateTicketID
	
	public double calculateTicketPrice() 
	{   int pricePerClass = 0;
		int addPerDay = 0;
		if (classType == 'e' || classType == 'E') { 
			pricePerClass = 850;
			addPerDay = 10;
			}//if
		else if (classType == 'b' || classType == 'B') {
			pricePerClass = 1500;
			addPerDay = 15;
			}//else if1
		else if (classType == 'f' || classType == 'F') {
			pricePerClass = 2500;
			addPerDay = 20;
			}//else if2
		double totalPrice = pricePerClass + (daysBeforeFlight * addPerDay);
		return totalPrice;	
	}
	@Override
	public String toString() 
	{return "Passenger: " + this.passengerName + "  ID: " + this.ticketID + "  Class: " + this.classType + "  Days Before Flight: " + this.daysBeforeFlight +
			"  Total: " + calculateTicketPrice() + "0";
	}//toString
	
	
}//Class FlightTicket


