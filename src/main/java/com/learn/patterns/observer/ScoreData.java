package com.learn.patterns.observer;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ScoreData {
    private int runs;
    private int wickets;
    private MatchEvent lastEvent;
}
