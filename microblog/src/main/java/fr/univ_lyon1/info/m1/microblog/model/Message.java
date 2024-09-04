package fr.univ_lyon1.info.m1.microblog.model;

import java.util.Date;
import java.text.SimpleDateFormat;

/**
 * Message and its own data.
 */
public class Message {
    private String content;
    private String datePublish;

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
        String pattern = "EEEEE dd MMMMM yyyy HH:mm:ss.SSSZ";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        this.datePublish = simpleDateFormat.format(new Date());

        //System.out.println(datePublish);
    }

}
