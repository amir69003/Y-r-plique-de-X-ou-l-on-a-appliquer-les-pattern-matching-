package fr.univ_lyon1.info.m1.microblog.model;


/**
 * Implements a scoring strategy for messages based on their length.
 */
public class LengthPostStategy implements ScoreStrategy {
    @Override
    public int calculateScore(final Message m) {
        return m.getContent().length();
    }
}
