package fr.univ_lyon1.info.m1.microblog.model;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Set;

/**
 * Class representing a scoring strategy based on the age of messages.
 * This strategy calculates the score of a message based on its publication date,
 * favoring more recent messages.
 */
public class ChronologicalPostStrategy implements ScoreStrategy {

    /**
     * Calculates the score of a message based on its publication date.
     *
     * @param m               The message for which the score is to be calculated.
     * @param bookmarkedWords A set of bookmarked words, not used in this strategy.
     * @param messageData     The data associated with the message, not used in this strategy.
     * @return An integer score representing the age of the message,
     *         where a higher score indicates a more recent message.
     *         If a parsing error occurs, returns Integer.MIN_VALUE.
     */
    @Override
    public int calculateScore(final Message m,
                              final Set<String> bookmarkedWords,
                              final MessageData messageData) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMMMM yyyy HH:mm:ss.SSSZ");
        try {
            Date messageDate = simpleDateFormat.parse(m.getDatePublish());
            long currentTime = System.currentTimeMillis();

            long ageInMs = currentTime - messageDate.getTime();

            long oneYearInMs = 365 * 24 * 60 * 60 * 1000;

            return (int) (oneYearInMs - ageInMs);
        } catch (Exception e) {
            System.out.println("Erreur de parsing : " + e.getMessage());
        }
        return Integer.MIN_VALUE; // En cas d'erreur de parsing, renvoie une très faible valeur
    }

    /**
     * Returns a string representation of the strategy.
     *
     * @return A string describing the strategy ("Message par ordre chronologique").
     */
    @Override
    public String toString() {
        return "Message par ordre chronologique";
    }
}
