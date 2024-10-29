package fr.univ_lyon1.info.m1.microblog.model;

import java.text.SimpleDateFormat;
import java.util.Date;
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
        ScoreStrategy bookmark = new BookmarkedWordStrategy();
        int score =  bookmark.calculateScore(m, bookmarkedWords, messageData);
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
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMMMM yyyy HH:mm:ss.SSSZ");
            try {
                Date leftMessageDate = simpleDateFormat.parse(leftMessage.getDatePublish());
                long currentTime = System.currentTimeMillis();

                long ageLeftInMs = currentTime - leftMessageDate.getTime();

                Date rightMessageDate = simpleDateFormat.parse(rightMessage.getDatePublish());


                long ageRightInMs = currentTime - rightMessageDate.getTime();
                long oneYearInMs = 365 * 24 * 60 * 60 * 1000;
                int scoreLeftDate = (int) oneYearInMs - (int) ageLeftInMs;
                int scoreRightDate = (int) oneYearInMs - (int) ageRightInMs;

                if (scoreLeftDate > scoreRightDate) {
                    return 1;
                } else if (scoreLeftDate < scoreRightDate) {
                    return -1;
                } else {
                    return 0;
                }
            } catch (Exception e) {
                System.out.println("Erreur de parsing : " + e.getMessage());
                return 0;
            }
        } else if (scoreLeft > scoreRight) {
            return 1;
        }
        throw new AssertionError("Case not covered in comparision");
    }

    @Override
    public String toString() {
        return "Messages Pertinents";
    }

}
