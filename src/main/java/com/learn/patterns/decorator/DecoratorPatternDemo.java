package com.learn.patterns.decorator;

public class DecoratorPatternDemo {

    public static void main(String[] args) {

        System.out.println("--- Ravi ---");
        Notifier ravi = new InAppNotifier();
        ravi.send("Server is down!");

        System.out.println();

        System.out.println("--- Priya ---");
        Notifier priya = new EmailDecorator(new InAppNotifier());

        priya.send("Server is down!");

        System.out.println();

        System.out.println("--- Arjun ---");
        Notifier arjun = new SMSDecorator(new EmailDecorator(new InAppNotifier()));

        arjun.send("Server is down!");

        System.out.println();

        System.out.println("--- Sneha ---");
        Notifier sneha = new WhatsAppDecorator(new SMSDecorator(new EmailDecorator(new InAppNotifier())));

        sneha.send("Server is down!");
    }
}