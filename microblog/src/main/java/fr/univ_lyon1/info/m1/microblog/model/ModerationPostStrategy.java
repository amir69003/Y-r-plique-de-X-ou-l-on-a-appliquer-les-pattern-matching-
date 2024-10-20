package fr.univ_lyon1.info.m1.microblog.model;

import java.util.Arrays;
import java.util.List;

public class ModerationPostStrategy implements ScoreStrategy{
    @Override
    public int calculateScore(Message m) {
        List<String> forbiddenWords = Arrays.asList("spam", "fake","fck");
        int malus=0;
        for(String w: forbiddenWords){
            if(m.getContent().contains(w)){
                malus-= 50;
            }
        }
        return malus;

    }
}
