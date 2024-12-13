package fr.univ_lyon1.info.m1.microblog.model;

import fr.univ_lyon1.info.m1.microblog.view.ThemeStrategy;

/**
 * User of the application.
 */
public class User {
    private String id;
    private ScoreStrategy strategy;
    private ThemeStrategy themeStrat;

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        User other = (User) obj;
        if (id == null) {
            if (other.id != null) {
                return false;
            }
        } else if (!id.equals(other.id)) {
            return false;
        }
        return true;
    }

    /**
     * Default constructor for User.
     * @param id must be a unique identifier.
     */
    public User(final String id) {
        this.id = id;
    }

    public ScoreStrategy getStrategy() {
        return strategy;
    }

    public void setStrategy(final ScoreStrategy strategy) {
        this.strategy = strategy;
    }
    
    public ThemeStrategy getThemeStrategy() {
        return themeStrat;
    }

    public void setThemeStrategy(final ThemeStrategy themeStrate) {
        this.themeStrat = themeStrate;
    }

    public String getId() {
        return id;
    }

    public void setId(final String id) {
        this.id = id;
    }
}
