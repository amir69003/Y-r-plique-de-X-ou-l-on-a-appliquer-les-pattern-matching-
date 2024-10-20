package fr.univ_lyon1.info.m1.microblog.model;

import java.util.HashSet;
import java.util.Set;

public interface ScoreStrategy {
    public int calculateScore(Message m);
}
