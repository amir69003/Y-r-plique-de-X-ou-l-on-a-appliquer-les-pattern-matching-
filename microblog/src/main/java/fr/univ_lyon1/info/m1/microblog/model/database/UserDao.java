package fr.univ_lyon1.info.m1.microblog.model.database;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import fr.univ_lyon1.info.m1.microblog.model.ScoreStrategy;
import fr.univ_lyon1.info.m1.microblog.model.ScoreStrategyFromString;
import fr.univ_lyon1.info.m1.microblog.model.User;

/**
 * Data Access Object (DAO) for the User class.
 * from a SQLite database.
 */
public class UserDao implements Dao<User> {

    @Override
    public void update(final Serializable id, final User user) {
        String sql = "UPDATE Users SET id = ?, strategy = ? WHERE id = ?";
        String strategy = user.getStrategy().getClass().getSimpleName();
        QuerySql.query(sql, user.getId(), strategy, (String) id);
    }

    /**
     * Create a user and add it to the database.
     * @param user the user to add
     */
    @Override
    public void add(final User user) {
        String sql = "INSERT OR IGNORE INTO Users (id, strategy) VALUES (?, ?)";
        String strategy = user.getStrategy().getClass().getSimpleName();
        QuerySql.query(sql, user.getId(), strategy);
    }

    /** Get all the users in the database. */
    @Override
    public Collection<User> findAll() {
        Collection<User> users = new ArrayList<>();
        String sql = "SELECT * FROM Users";

        ResultSet res = QuerySql.querySelect(sql);
        try {
            while (res.next()) {
                String id = res.getString("id");
                String strategyName = res.getString("strategy");

                User user = new User(id);
                ScoreStrategy strategy = new ScoreStrategyFromString().createStrategy(strategyName);
                user.setStrategy(strategy);
                users.add(user);
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de la recuperation des users : " + e);
        }

        return users;
    }

    @Override
    public User findOne(final Serializable id) {
        String sql = "SELECT * FROM Users WHERE id = ?";
        ResultSet res = QuerySql.querySelect(sql, (String) id);

        try {
            String userId = res.getString("id");
            String strategyName = res.getString("strategy");

            User user = new User(userId);
            ScoreStrategy strategy = new ScoreStrategyFromString().createStrategy(strategyName);
            user.setStrategy(strategy);

            return user;

        } catch (SQLException e) {
            System.out.println("Erreur lors de la recuperation du user :" + (String) id);
        }
        return null;
    }

    @Override
    public void delete(final User user) {
        String sql = "DELETE FROM Users WHERE id = ?";
        QuerySql.query(sql, user.getId());
    }
}
