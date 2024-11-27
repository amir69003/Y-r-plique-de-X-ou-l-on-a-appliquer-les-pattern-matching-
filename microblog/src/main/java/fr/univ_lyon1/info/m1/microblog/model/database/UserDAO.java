package fr.univ_lyon1.info.m1.microblog.model.database;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import fr.univ_lyon1.info.m1.microblog.model.ScoreStrategy;
import fr.univ_lyon1.info.m1.microblog.model.ScoreStrategyFromString;
import fr.univ_lyon1.info.m1.microblog.model.User;

/**
 * Data Access Object (DAO) for the User class.
 * from a SQLite database.
 */
public class UserDAO {

    /** Get all existing strategies. */
    public List<ScoreStrategy> getStrategys() {
        List<ScoreStrategy> strategys = new ArrayList<>();
        strategys.add(new ScoreStrategyFromString().createStrategy("ChronologicalPostStrategy"));
        strategys.add(new ScoreStrategyFromString().createStrategy("RevelantPostStrategy"));
        strategys.add(new ScoreStrategyFromString().createStrategy("RevelantRecentPostStrategy"));
        return strategys;
    }

    /** Set scoring method for specified user. */
    public void setScoringStrategy(final String strategy, final String idUser) {
        String sql = "UPDATE Users SET strategy = ? WHERE id = ?";
        QuerySql.query(sql, strategy, idUser);
    }

    /**
     * Create a user and add it to the database.
     * @param id the id of the user
     */
    public void createUser(final String id) {
        String sql = "INSERT OR IGNORE INTO Users (id, strategy) VALUES (?, ?)";
        String strategy = "RevelantRecentPostStrategy";
        QuerySql.query(sql, id, strategy);
    }

    /** Get all the users in the database. */
    public Collection<User> getUsers() {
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
}
