package fr.univ_lyon1.info.m1.microblog.model.database;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test the MessageDataDao class with a test for each method.
 */
public final class TestMessageDataDao {
    
    private MessageDataDao messageDataDao;

    @BeforeAll
    static void setUp() {
        String sql = "CREATE TABLE IF NOT EXISTS MessageData (" 
            + "user_id TEXT,"  
            + "message_id TEXT," 
            + "bookmarked TEXT," 
            + "score TEXT," 
            + "words TEXT," 
            + "PRIMARY KEY (user_id, message_id)," 
            + "FOREIGN KEY (user_id) REFERENCES Users(id) ON DELETE CASCADE," 
            + "FOREIGN KEY (message_id) REFERENCES Message(id) ON DELETE CASCADE)";
        QuerySql.query(sql);
    }

    @BeforeEach
    void cleanTable() {
        messageDataDao = new MessageDataDao(new UserDao(), new MessageDao());
        String sql = "DELETE FROM MessageData WHERE user_id LIKE 'Test%'";
        QuerySql.query(sql);
    }

    @Test 
    void testAdd() {
        
    }

    @AfterAll
    static void clean() {
        String sql = "DELETE FROM MessageData WHERE user_id LIKE 'Test%'";
        QuerySql.query(sql);
    }
}
