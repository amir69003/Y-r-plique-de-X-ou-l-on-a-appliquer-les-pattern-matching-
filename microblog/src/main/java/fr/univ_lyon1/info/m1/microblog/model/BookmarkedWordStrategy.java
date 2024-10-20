package fr.univ_lyon1.info.m1.microblog.model;

import java.util.Set;

/**
 * Implements a scoring strategy for messages based on bookmarked words.
 * This strategy calculates a score for a given message by counting
 * the occurrences of words that are bookmarked by the user.
 */
public class BookmarkedWordStrategy  implements  ScoreStrategy {
    private Set<String> bookmarkedWords;
    private MessageData messageData;

    /**
     * Constructs a BookmarkedWordStrategy with the specified set of bookmarked words
     * and message data.
     *
     * @param bookmarkedWords a set of words that the user has bookmarked
     **/
    public BookmarkedWordStrategy(final Set<String> bookmarkedWords,
                                  final MessageData messageData) {
        this.bookmarkedWords = bookmarkedWords;
        this.messageData = messageData;
    }

    /**
     * Calculates the score for a given message based on the presence of
     * bookmarked words in the message data.
     *
     * @param m the message to be scored
     **/
    @Override
    public int calculateScore(final Message m) {
        int score = 0;
        for (String w : messageData.getWords()) {
            if (bookmarkedWords.contains(w)) {
                score++;
            }
        }
        return score;
    }
}
