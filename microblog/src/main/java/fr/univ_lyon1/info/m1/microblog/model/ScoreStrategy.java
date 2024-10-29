package fr.univ_lyon1.info.m1.microblog.model;

import java.util.Set;

/**
 * Abstract Scoring of messages .
 */
public interface ScoreStrategy {
    /**
     * Calculate the score for a message.
     *
     * @param m the message
     * @return the score
     * */
    int calculateScore(Message m, Set<String> bookmarkedWords, MessageData messageData);
}
