package edu.ticket;

public class TicketFactory {

    public Ticket create(String channel, String type) {
        ChannelStrategy channelStrategy;
        if ("WEB".equalsIgnoreCase(channel)) {
            channelStrategy = new WebChannelStrategy();
        } else if ("EMAIL".equalsIgnoreCase(channel)) {
            channelStrategy = new EmailChannelStrategy();
        } else {
            throw new IllegalArgumentException("Unsupported channel: " + channel);
        }

        TicketTypeStrategy typeStrategy;
        if ("BUG".equalsIgnoreCase(type)) {
            typeStrategy = new TicketTypeBugStrategy();
        } else {
            typeStrategy = new TicketTypeSupportStrategy();
        }

        return new Ticket(channelStrategy, typeStrategy);
    }
}

