package edu.ticket;

public class InProgressTicketState implements TicketState {

    @Override
    public void handle(Ticket ticket) {
        System.out.println("Working on ticket");
        ticket.getTypeStrategy().respond();
        ticket.setState(new ResolvedTicketState());
    }
}

