package fr.univ_lyon1.info.m1.microblog.controller;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.Y;


public class Controller {
    private final Y model;

    public Controller(final Y y) {
        this.model = y;
    }

    public void addMessage(final Message message) {
        this.model.add(message);
    }

    public void setBookmarked(final Message m, final User u, final boolean bookmarked) {
        this.model.setBookmarked(m, u, bookmarked);
    }
}
