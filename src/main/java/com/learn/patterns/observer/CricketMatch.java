package com.learn.patterns.observer;

import java.util.ArrayList;
import java.util.List;

public class CricketMatch implements MatchSubject {
    private List<MatchObserver> observers = new ArrayList<>();
    private ScoreData scoreData;

    @Override
    public void subscribe(MatchObserver observer) {
        observers.add(observer);
    }

    @Override
    public void unsubscribe(MatchObserver observer) {
        observers.remove(observer);

    }

    @Override
    public void notifyObservers() {
        observers.forEach(o -> o.update(scoreData));
    }

    @Override
    public void updateScore(ScoreData score) {
        this.scoreData = score;
        notifyObservers();

    }
}
