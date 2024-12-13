package fr.univ_lyon1.info.m1.microblog.model.database;

import org.junit.Test;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import fr.univ_lyon1.info.m1.microblog.model.ScoreStrategyFromString;
import fr.univ_lyon1.info.m1.microblog.model.User;

/**
 * Test the UserDao class with a test for each method.
 */
public class TestUserDao {
    
    private UserDao userDao;

    @BeforeAll
    void setUpDB() {
        String sql = "CREATE TABLE IF NOT EXISTS Users (" 
            + "id TEXT PRIMARY KEY ,"
            + "strategy TEXT)";
        QuerySql.query(sql);
    }

    @BeforeEach
    void cleanTable() {
        userDao = new UserDao();
        String sql = "DELETE FROM Users WHERE id LIKE 'Test%'";
        QuerySql.query(sql);
    }

    @Test
    void testAdd() {
        User user = new User("Test% toto");
        user.setStrategy(new ScoreStrategyFromString().createStrategy("ChronologicalPostStrategy"));
        userDao.add(user);
    }

    @AfterAll
    void clean() {
        String sql = "DELETE FROM Users WHERE id LIKE 'Test%'";
        QuerySql.query(sql);
    }
}
