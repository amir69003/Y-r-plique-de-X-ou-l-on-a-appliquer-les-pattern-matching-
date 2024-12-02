package fr.univ_lyon1.info.m1.microblog.model;


import java.util.Set;

/**
 * Implements a scoring strategy for messages based on their length.
 */
public final class LengthPostStategy implements ScoreStrategy {
    private static LengthPostStategy instance;

    private LengthPostStategy() { }

    /** Function that returns only one instance of the class. */
    public static LengthPostStategy getInstance() {
        if (instance == null) {
            instance = new LengthPostStategy();
        }
        return instance;
    }
    @Override
    public int calculateScore(final Message m,
                              final Set<String> bookmarkedWords,
                              final MessageData messageData) {
        return m.getContent().length();
    }

    @Override
    public int compare(final Message leftMessage,
                       final MessageData leftData,
                       final Message rightMessage,
                       final MessageData rightData) {
        int scoreLeft = leftData.getScore();
        int scoreRight = rightData.getScore();

        if (leftData.isBookmarked() && !rightData.isBookmarked()) {
            return 1;
        }
        if (!leftData.isBookmarked() && rightData.isBookmarked()) {
            return -1;
        }

        if (scoreLeft < scoreRight) {
            return -1;
        } else if (scoreLeft == scoreRight) {
            return 0;
        } else if (scoreLeft > scoreRight) {
            return 1;
        }
        throw new AssertionError("Case not covered in comparision");
    }

}
