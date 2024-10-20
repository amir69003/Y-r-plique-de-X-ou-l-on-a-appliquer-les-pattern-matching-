package fr.univ_lyon1.info.m1.microblog.model;

import java.util.Set;


/**
 * Strategy to calculate the score for a message based on the presence of
 * bookmarked words in the message data and the date of the message.
 */
public class RevelantPostStrategy implements ScoreStrategy {
    private final Set<String> bookmarkedWords;
    private final MessageData messageData;

    /**
     * Constructs a BookmarkedWordStrategy with the specified set of bookmarked words
     * and message data.
     *
     * @param bookmarkedWords a set of words that the user has bookmarked
     * @param messageData the message data containing the words to be evaluated
     */
    public RevelantPostStrategy(final Set<String> bookmarkedWords, final MessageData messageData) {
        this.bookmarkedWords = bookmarkedWords;
        this.messageData = messageData;
    }

    /**
     * Calculates the score for a given message based on the presence of
     * bookmarked words in the message data.
     *
     * @param m the message to be scored
     * @return the calculated score, which is the count of bookmarked words found
     *         in the message data
     */
    @Override
    public int calculateScore(final Message m) {
        ScoreStrategy recent = new RecentPostStrategy();
        ScoreStrategy bookmark = new BookmarkedWordStrategy(bookmarkedWords, messageData);
        int score = recent.calculateScore(m) + bookmark.calculateScore(m);
        return score;
    }
}
