package org.faddah.faddahdemo;

public class WhatsAppSmsSender implements SmsSender{

    @Override
    public void send(String to) {
        System.out.println("WhatsApp SMS Sender");
        System.out.println("Sending SMS to " + to);

    }
}
