package edu.ticket;

public class ClosedTicketState implements TicketState {

    @Override
    public void handle(Ticket ticket) {
        System.out.println("Ticket closed");
    }
}

