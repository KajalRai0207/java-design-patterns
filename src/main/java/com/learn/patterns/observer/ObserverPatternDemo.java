package com.learn.patterns.observer;

public class ObserverPatternDemo {
    public static void main(String[] args) {

        ScoreData scoreData1 = new ScoreData(45, 0, MatchEvent.BOUNDARY); //3 observers react, push stays silent
        ScoreData scoreData2 = new ScoreData(46, 0, MatchEvent.SINGLE); // 3 observers react, push stays silent
        ScoreData scoreData3 = new ScoreData(46, 1, MatchEvent.WICKET); //ALL 4 observers react
        ScoreData scoreData4 = new ScoreData(50, 1, MatchEvent.BOUNDARY);

        ScoreboardUI scoreboardUI = new ScoreboardUI();
        CommentaryBox commentaryBox = new CommentaryBox();
        FantasyTracker fantasyTracker = new FantasyTracker();
        PushNotificationService pushNotificationService = new PushNotificationService();

        CricketMatch match = new CricketMatch();

        match.subscribe(scoreboardUI);
        match.subscribe(commentaryBox);
        match.subscribe(fantasyTracker);
        match.subscribe(pushNotificationService);

        System.out.println("----BOUNDARY----");
        match.updateScore(scoreData1);
        System.out.println("----SINGLE----");
        match.updateScore(scoreData2);
        System.out.println("----WICKET----");
        match.updateScore(scoreData3);
        match.unsubscribe(fantasyTracker);
        System.out.println("----BOUNDARY (Fantasy Unsubscribed)----");
        match.updateScore(scoreData4);
    }
}
