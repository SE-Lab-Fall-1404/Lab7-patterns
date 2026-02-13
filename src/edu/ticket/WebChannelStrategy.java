package edu.ticket;

public class WebChannelStrategy implements ChannelStrategy {

    @Override
    public void onReceive() {
        System.out.println("Received from web");
    }
}
