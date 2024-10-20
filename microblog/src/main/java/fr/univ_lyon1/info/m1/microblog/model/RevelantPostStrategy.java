package fr.univ_lyon1.info.m1.microblog.model;

import java.util.Set;

public class RevelantPostStrategy implements ScoreStrategy{
    private Set<String> bookmarkedWords;
    private MessageData messageData;

    public RevelantPostStrategy(Set<String> bookmarkedWords, MessageData messageData) {
        this.bookmarkedWords = bookmarkedWords;
        this.messageData = messageData;
    }
    @Override
    public int calculateScore(Message m) {
        ScoreStrategy recent= new RecentPostStrategy();
        ScoreStrategy bookmark = new BookmarkedWordStrategy(bookmarkedWords,messageData);
        int score= recent.calculateScore(m)+bookmark.calculateScore(m);
        return score;
    }
}
