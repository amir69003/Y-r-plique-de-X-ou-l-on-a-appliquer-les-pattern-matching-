package fr.univ_lyon1.info.m1.microblog.model;

import java.util.Set;

public class BookmarkedWordStrategy  implements  ScoreStrategy{
    private Set<String> bookmarkedWords;
    private MessageData messageData;
    public BookmarkedWordStrategy(Set<String> bookmarkedWords,MessageData messageData) {
        this.bookmarkedWords = bookmarkedWords;
        this.messageData = messageData;
    }
    @Override
    public int calculateScore(Message m) {
        int score = 0;
        for (String w : messageData.getWords()) {
            if (bookmarkedWords.contains(w)) {
                score++;
            }
        }
        return score;
    }
}
