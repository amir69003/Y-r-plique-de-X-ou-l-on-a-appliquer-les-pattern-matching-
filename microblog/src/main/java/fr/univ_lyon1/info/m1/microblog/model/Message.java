package fr.univ_lyon1.info.m1.microblog.model;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Message and its own data.
 */
public class Message {
    private final String content;
    private final String datePublish;

    public String getContent() {
        return content;
    }
    public String getDatePublish() {
        return datePublish;
    }

    /**
     * Build a Message object from it's (String) content.
     */
    public Message(final String content) {
        this.content = content;
        //ici on initialise le format de la date puis avec newDate() on recupére la date récente
        String pattern = "dd MMMMM yyyy HH:mm:ss.SSSZ";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        this.datePublish = simpleDateFormat.format(new Date());

        //System.out.println(datePublish);
    }
    /**
     * Build a Message object from it's (String) content with possibility to personalize the date.
     */
    public Message(final String content, final Date date) {
        this.content = content;
        //ici on initialise le format de la date puis avec newDate() on recupére la date récente
        String pattern = "dd MMMMM yyyy HH:mm:ss.SSSZ";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        this.datePublish = simpleDateFormat.format(date);
    }
}
