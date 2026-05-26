package com.learn.patterns.decorator;

public class InAppNotifier implements Notifier {

    @Override
    public void send(String message) {
        System.out.println("In-App : " + message);

    }
}
