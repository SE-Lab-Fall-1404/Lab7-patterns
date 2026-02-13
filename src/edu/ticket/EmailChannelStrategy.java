package edu.ticket;

public class EmailChannelStrategy implements ChannelStrategy {

    @Override
    public void onReceive() {
        System.out.println("Received from email");
    }
}
