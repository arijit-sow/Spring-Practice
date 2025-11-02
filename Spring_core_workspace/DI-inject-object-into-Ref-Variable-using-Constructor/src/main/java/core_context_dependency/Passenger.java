//DI: inject object into reference-variable using constructor.
//POJO class
//Passenger.java
package core_context_dependency;
public class Passenger {
	Ticket ticket;

	public Passenger(Ticket ticket) {
	
		this.ticket = ticket;
	}
	public void travel() {
		ticket.bookTicket();
		System.out.println("Passenger is Travelling");
	}
}