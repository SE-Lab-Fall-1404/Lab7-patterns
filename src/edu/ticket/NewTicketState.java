package edu.ticket;

public class NewTicketState implements TicketState {

    @Override
    public void handle(Ticket ticket) {
        System.out.println("Ticket created");
        ticket.getChannelStrategy().onReceive();
        ticket.setState(new AssignedTicketState());
        ticket.getTypeStrategy().assign();
        ticket.setState(new InProgressTicketState());
        ticket.getTypeStrategy().respond();
        ticket.setState(new ResolvedTicketState());
        ticket.setState(new ClosedTicketState());
        System.out.println("Ticket closed");
    }
}

