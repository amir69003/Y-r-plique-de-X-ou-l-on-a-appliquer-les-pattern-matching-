package fr.univ_lyon1.info.m1.microblog.model;

import java.util.Set;


/**
 * Strategy to calculate the score for a message based on the presence of
 * bookmarked words in the message data and the date of the message.
 */
public class RevelantPostStrategy implements ScoreStrategy {


    /**
     * Calculates the score for a given message based on the presence of
     * bookmarked words in the message data.
     *
     * @param m the message to be scored
     * @return the calculated score, which is the count of bookmarked words found
     *         in the message data
     */
    @Override
    public int calculateScore(final Message m,
                              final Set<String> bookmarkedWords,
                              final MessageData messageData) {
        ScoreStrategy recent = new RecentPostStrategy();
        ScoreStrategy bookmark = new BookmarkedWordStrategy();
        int score = recent.calculateScore(m, bookmarkedWords, messageData)
                +   bookmark.calculateScore(m, bookmarkedWords, messageData);
        return score;
    }

    @Override
    public String toString() {
        return "Messages pertinents récents";
    }
}
