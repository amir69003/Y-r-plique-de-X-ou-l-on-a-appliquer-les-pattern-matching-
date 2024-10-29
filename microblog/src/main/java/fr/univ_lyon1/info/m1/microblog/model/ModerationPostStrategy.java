package fr.univ_lyon1.info.m1.microblog.model;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

/**
 * Implements a scoring strategy for messages based on moderation criteria.
 * This strategy calculates a score for a given message by penalizing it
 * for the presence of forbidden words.
 * <p>
 * The following words are considered forbidden:
 * <ul>
 *     <li>spam</li>
 *     <li>fake</li>
 *     <li>fck</li>
 * </ul>
 * Each occurrence of a forbidden word results in a penalty of 50 points.
 * </p>
 */
public class ModerationPostStrategy implements ScoreStrategy {
    @Override
    public int calculateScore(final Message m,
                              final Set<String> bookmarkedWords,
                              final MessageData messageData) {
        List<String> forbiddenWords = Arrays.asList("spam", "fake", "fck");
        int malus = 0;
        for (String w: forbiddenWords) {
            if (m.getContent().contains(w)) {
                malus -= 50;
            }
        }
        return malus;

    }
}
