package fr.univ_lyon1.info.m1.microblog.model;


import java.util.Set;

/**
 * Implements a scoring strategy for messages based on their length.
 */
public class LengthPostStategy implements ScoreStrategy {
    @Override
    public int calculateScore(final Message m,
                              final Set<String> bookmarkedWords,
                              final MessageData messageData) {
        return m.getContent().length();
    }
}
