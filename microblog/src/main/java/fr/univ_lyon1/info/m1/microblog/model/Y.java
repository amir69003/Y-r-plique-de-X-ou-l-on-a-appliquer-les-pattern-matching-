package fr.univ_lyon1.info.m1.microblog.model;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.Map.Entry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Calendar;
import java.util.Date;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Collections;

/**
 * Toplevel class for the Y microbloging application's model.
 */
public class Y {
    private final List<User> users = new ArrayList<>();
    private final Map<Message, Map<String, MessageData>> messages = new HashMap<>();
    private final PropertyChangeSupport support = new PropertyChangeSupport(this);
    private ScoreStrategy scoreStrategy;

    /**
     * Adds a property change listener that will be notified of changes to the object's properties.
     *
     * @param listener the PropertyChangeListener to be added.
     *                 This listener will receive notifications when properties change.
     */
    public void addListener(final PropertyChangeListener listener) {
        this.support.addPropertyChangeListener(listener);
        this.support.firePropertyChange("update", null, null);
    }

    /**
     * Set scoring method for specified user with the index.
     */
    public void setScoringStrategy(final ScoreStrategy scoreStrategy, final int index) {
        users.get(index).setStrategy(scoreStrategy);
    }

    /**
     * Create a user and add it to the user's registry.
     * @param id the id of the user
     */
    public User createUser(final String id) {
        User u = new User(id);
        users.add(u);
        this.support.firePropertyChange("update", null, null);
        return u;
    }

    /**
     * Create an example set of users and messages, for testing.
     */
    public void createExampleMessages() {

        // Créer une instance de Calendar et définir la date actuelle
        Calendar calendare = Calendar.getInstance();
        calendare.add(Calendar.DAY_OF_MONTH, -8);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, -3);
        Date dateMinus7days = calendare.getTime();
        Date dateMinus3days = calendar.getTime();

        // Récupérer la nouvelle date
        createUser("foo");
        createUser("bar");
        Message m1 = new Message("Hello, world!", dateMinus7days);
        add(m1);
        Message m2 = new Message("What is this message?", dateMinus3days);
        add(m2);
        add(new Message("Good bye, world!"));
        add(new Message("Hello, you!"));
        add(new Message("Hello hello, world world world."));
    }

    /** Get the users in the registry. */
    public Collection<User> getUsers() {
        return users;
    }

    /**
     * Sets the bookmarked status of a specific message for a given user.
     * @param m the message to be bookmarked
     * @param u the user who wants to bookmark the message
     * @param bookmarked the desired bookmarked status (true to bookmark, false to unbookmark)
     */
    public void setBookmarked(final Message m, final User u, final boolean bookmarked) {
        messages.get(m).get(u.getId()).setBookmarked(bookmarked);
        this.support.firePropertyChange("update", null, null);
    }

    /** Post a message. */
    public void add(final Message message) {
        Map<String, MessageData> msgd = new HashMap<>();
        users.forEach(user -> {
            msgd.put(user.getId(), new MessageData());
        });
        messages.put(message, msgd);
        this.support.firePropertyChange("update", null, null);
    }


    /**
     * Gets a sorted list of messages and associated data for a given user.
     *
     * @param user the user for whom messages are requested.
     * @return a LinkedHashMap containing the sorted messages
     *         and their associated data for the user.
     */
    public LinkedHashMap<Message, MessageData> getMessages(final User user) {
        Map<Message, MessageData> messageData = new HashMap<>();

        messages.forEach((msg, msgd) -> {
            messageData.put(msg, msgd.get(user.getId()));
        });

        if (user.getStrategy() == null) {
            user.setStrategy(new RevelantRecentPostStrategy());
            new BookmarkScoring().computeScores(messageData, user.getStrategy());
         } else {
            new BookmarkScoring().computeScores(messageData, user.getStrategy());
         }


        LinkedHashMap<Message, MessageData> sortedMessageList = new LinkedHashMap<>();
        messageData.entrySet()
            .stream()
            .sorted(Collections.reverseOrder((Entry<Message, MessageData> left,
                    Entry<Message, MessageData> right) -> {
                return user.getStrategy().compare(left.getKey(),
                                             left.getValue(),
                                             right.getKey(),
                                             right.getValue());
            }))
            .forEach((Entry<Message, MessageData> e) -> {
                if (e.getValue().getScore() > 0) {
                    sortedMessageList.put(e.getKey(), e.getValue());
                }
            });

        return sortedMessageList;
    }
}
