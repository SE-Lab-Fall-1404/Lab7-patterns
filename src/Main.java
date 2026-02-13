import edu.ticket.Ticket;
import edu.ticket.TicketFactory;

public class Main {

    public static void main(String[] args) {
        TicketFactory factory = new TicketFactory();

        Ticket webBugTicket = factory.create("WEB", "BUG");
        webBugTicket.handle();

        System.out.println("----");

        Ticket emailSupportTicket = factory.create("EMAIL", "SUPPORT");
        emailSupportTicket.handle();
    }
}

