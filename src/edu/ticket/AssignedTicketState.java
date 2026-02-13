package edu.ticket;

public class AssignedTicketState implements TicketState {

    @Override
    public void handle(Ticket ticket) {
        // In this simple design, assignment is handled immediately in NewTicketState.
        // This state is kept to reflect the lifecycle if we want to extend it later.
        ticket.getTypeStrategy().assign();
        ticket.setState(new InProgressTicketState());
    }
}

