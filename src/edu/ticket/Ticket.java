package edu.ticket;

public class Ticket {

    private TicketState state;
    private final ChannelStrategy channelStrategy;
    private final TicketTypeStrategy typeStrategy;

    public Ticket(ChannelStrategy channelStrategy, TicketTypeStrategy typeStrategy) {
        this.channelStrategy = channelStrategy;
        this.typeStrategy = typeStrategy;
        this.state = new NewTicketState();
    }

    public void setState(TicketState state) {
        this.state = state;
    }

    public ChannelStrategy getChannelStrategy() {
        return channelStrategy;
    }

    public TicketTypeStrategy getTypeStrategy() {
        return typeStrategy;
    }

    public void handle() {
        state.handle(this);
        System.out.println("Logging ticket handling");
    }
}

