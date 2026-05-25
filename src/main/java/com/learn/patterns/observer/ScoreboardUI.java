package com.learn.patterns.observer;

public class ScoreboardUI implements MatchObserver {
    @Override
    public void update(ScoreData scoreData) {
        System.out.println("ScoreBoard : " + scoreData.getRuns() + "/" + scoreData.getWickets());
    }
}
