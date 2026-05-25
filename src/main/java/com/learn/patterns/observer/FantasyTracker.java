package com.learn.patterns.observer;

public class FantasyTracker implements MatchObserver {

    @Override
    public void update(ScoreData scoreData) {
        MatchEvent event = scoreData.getLastEvent();
        switch (event) {
            case BOUNDARY:
                System.out.println("Fantasy: +4 points");
                break;
            case WICKET:
                System.out.println("Fantasy: -10 points");
                break;
            case SINGLE:
                System.out.println("Fantasy: +1 points");
                break;
            default:
                System.out.println("Fantasy: 0 points");
                break;
        }
    }
}
