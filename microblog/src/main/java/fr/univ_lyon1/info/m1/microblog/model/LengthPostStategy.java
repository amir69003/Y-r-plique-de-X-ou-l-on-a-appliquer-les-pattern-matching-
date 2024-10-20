package fr.univ_lyon1.info.m1.microblog.model;

public class LengthPostStategy implements ScoreStrategy{
    @Override
    public int calculateScore(Message m) {
        return m.getContent().length();
    }
}
