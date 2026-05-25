package com.learn.patterns.observer;

public class PushNotificationService implements MatchObserver {

    @Override
    public void update(ScoreData scoreData) {
        MatchEvent lastEvent = scoreData.getLastEvent();

        if (lastEvent == MatchEvent.WICKET) {
            System.out.println("Push: WICKET! Score is " + scoreData.getRuns() + "/" + scoreData.getWickets());
        }
    }
}
