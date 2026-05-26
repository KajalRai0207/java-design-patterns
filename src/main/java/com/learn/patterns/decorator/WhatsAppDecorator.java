package com.learn.patterns.decorator;

public class WhatsAppDecorator extends NotifierDecorator {

    public WhatsAppDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        notifier.send(message);
        System.out.println("WhatsApp : " + message);
    }
}
