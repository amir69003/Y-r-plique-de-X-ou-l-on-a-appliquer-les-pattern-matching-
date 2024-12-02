package fr.univ_lyon1.info.m1.microblog.model;

import java.util.Set;


/**
 * Strategy to calculate the score for a message based on the presence of
 * bookmarked words in the message data and the date of the message.
 */
public final class RevelantRecentPostStrategy implements ScoreStrategy {
    private static RevelantRecentPostStrategy instance;

    private RevelantRecentPostStrategy() { }

    /** Function that returns only one instance of the class. */
    public static RevelantRecentPostStrategy getInstance() {
        if (instance == null) {
            instance = new RevelantRecentPostStrategy();
        }
        return instance;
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
    public int calculateScore(final Message m,
                              final Set<String> bookmarkedWords,
                              final MessageData messageData) {
        ScoreStrategy recent = new ScoreStrategyFromString().createStrategy(
                "RecentPostStrategy"
                        );
        ScoreStrategy bookmark = new ScoreStrategyFromString().createStrategy(
                "BookmarkedWordStrategy"
                        );
        int score = recent.calculateScore(m, bookmarkedWords, messageData)
                +   bookmark.calculateScore(m, bookmarkedWords, messageData);
        return score;
    }

    /**
     * Compare two messages based on their score.
     *
     * @param leftData the left message Data
     * @param leftMessage the left message
     * @param rightData the right message data
     * @param rightMessage the right message
     * */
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
    @Override
    public String toString() {
        return "Messages pertinents récents";
    }
}
