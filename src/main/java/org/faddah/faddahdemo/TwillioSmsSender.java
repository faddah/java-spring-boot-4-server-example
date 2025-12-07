package org.faddah.faddahdemo;

public class TwillioSmsSender implements SmsSender{

    @Override
    public void send(String to) {
        System.out.println("Twillio SMS Sender");
        System.out.println("Sending SMS to " + to);

    }
}
