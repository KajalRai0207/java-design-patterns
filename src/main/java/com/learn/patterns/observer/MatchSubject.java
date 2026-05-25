package com.learn.patterns.observer;

public interface MatchSubject {
    void subscribe(MatchObserver observer);

    void unsubscribe(MatchObserver observer);

    void notifyObservers();

    void updateScore(ScoreData score);
}
