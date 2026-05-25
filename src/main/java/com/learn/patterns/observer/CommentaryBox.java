package com.learn.patterns.observer;

public class CommentaryBox implements MatchObserver {

    @Override
    public void update(ScoreData scoreData) {
        MatchEvent event = scoreData.getLastEvent();
        switch (event) {
            case BOUNDARY:
                System.out.println("Commentary: Shot! That's a boundary!");
                break;
            case WICKET:
                System.out.println("Commentary: OUT! Big wicket falls!");
                break;
            case SINGLE:
                System.out.println("Commentary: They scamper through for a single");
                break;
            case DOT:
                System.out.println("Commentary: That's a dot ball");
                break;
            default:
                System.out.println("Commentary: Processing");
                break;

        }
    }
}
