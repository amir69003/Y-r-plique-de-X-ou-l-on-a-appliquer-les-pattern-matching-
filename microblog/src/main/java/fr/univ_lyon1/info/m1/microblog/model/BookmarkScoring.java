package fr.univ_lyon1.info.m1.microblog.model;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Scoring of messages based on bookmarks.
 */
public class BookmarkScoring {

    /** Compute the score for all messages in messagesData. */
    public void computeScores(final Map<Message, MessageData> messagesData) {
        Set<Message> messages = messagesData.keySet();
        Set<String> bookmarkedWords = new HashSet<>();

        messages.forEach((Message m) -> {
            MessageData d = messagesData.get(m);
            String[] w = m.getContent().toLowerCase().split("[^\\p{Alpha}]+");
           // String[] x = m.getDatePublish().toLowerCase().split("[^\\p{Alpha}]+");
            Set<String> words = new HashSet<>();
            words.addAll(Arrays.asList(w)); // For some reason, Set.of refuses duplicates
           // words.addAll(Arrays.asList(x)); // For some reason, Set.of refuses duplicates
            d.setWords(words);
            if (d.isBookmarked()) {
                bookmarkedWords.addAll(words);
            }
        });

        messages.forEach((Message m) -> {
            MessageData d = messagesData.get(m);
            int score = 0;
            ScoreStrategy bookmarkStrategy = new BookmarkedWordStrategy(bookmarkedWords,d);
            score += bookmarkStrategy.calculateScore(m);
            ScoreStrategy recentPost = new RecentPostStrategy();
            score += recentPost.calculateScore(m);
            ScoreStrategy malusPost =new ModerationPostStrategy();
            score += malusPost.calculateScore(m);
            d.setScore(score);
        });






    }

}
