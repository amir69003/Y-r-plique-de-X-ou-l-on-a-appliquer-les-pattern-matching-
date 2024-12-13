package fr.univ_lyon1.info.m1.microblog.model.database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import javafx.util.Pair;

/**
 * Test the MessageDao class with a test for each method.
 */
public final class TestMessageDao {
    
    private MessageDao messageDao;

    @BeforeAll
    static void setUpDB() {
        String sql = "CREATE TABLE IF NOT EXISTS Message ("
            + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
            + "content TEXT," 
            + "date TEXT)";
        QuerySql.query(sql);
    }

    @BeforeEach
    void cleanTable() {
        messageDao = new MessageDao();
        String sql = "DELETE FROM Message WHERE content LIKE 'Test%'";
        QuerySql.query(sql);
    }

    @Test
    void testAdd() {
        Date now = new Date();
        Message message = new Message("Test% Hello World !", now);
        
        messageDao.add(message);

        assertNotNull(message.getId());

        String sql = "SELECT * FROM Message WHERE id = ?";
        String id = String.valueOf(message.getId());
        Pair<ResultSet, Connection> result = QuerySql.querySelect(sql, id);
        ResultSet res = result.getKey();
        try {
            String idString = res.getString("id");
            String content = res.getString("content");
            String dateString = res.getString("date");

            result.getValue().close();

            assertEquals(id, idString);
            assertEquals("Test% Hello World !", content);

            String pattern = "dd/MM/yyyy • HH:mm:ss:SSS";
            SimpleDateFormat sdf = new SimpleDateFormat(pattern);
            String datePublish = sdf.format(now);

            assertEquals(datePublish, dateString);

        } catch (SQLException e) {
            System.out.println("Erreur testAdd MessageDao !");
            assertEquals(true, false);
        }
    }

    @Test
    void testUpdate() {
        Message message = new Message("Test% Hello World !");
        messageDao.add(message);

        assertNotNull(message.getId());
        
        Message newMessage = new Message("Test% Update Hello World !");
        newMessage.setId(message.getId());
        messageDao.update(message.getId(), newMessage);

        String sql = "SELECT * FROM Message WHERE id = ?";
        String id = String.valueOf(message.getId());

        Pair<ResultSet, Connection> result = QuerySql.querySelect(sql, id);
        ResultSet res = result.getKey();

        try {
            String content = res.getString("content");
            result.getValue().close();

            assertEquals(newMessage.getContent(), content);

        } catch (SQLException e) {
            System.out.println("Erreur testUpdate MessageDao !");
            assertEquals(true, false);
        }
    }

    @Test
    void testfindOne() {
        Message message = new Message("Test% Hello World !");
        messageDao.add(message);
        Message messageFind = messageDao.findOne(message.getId());

        assertEquals(message.getContent(), messageFind.getContent());
        assertEquals(message.getId(), messageFind.getId());
    }

    @Test
    void testFindAll() {
        List<Message> messages = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            messages.add(new Message("Test% Hello World !" + i));
            messageDao.add(messages.get(i));
        }
        
        List<Message> messagesFindAll = (List<Message>) messageDao.findAll()
            .stream()
            .filter(m -> m.getContent().startsWith("Test%"))
            .collect(Collectors.toList());
        
        assertEquals(messages.size(), messagesFindAll.size());

        for (int i = 0; i < 4; i++) {
            assertEquals(messages.get(i).getContent(), messagesFindAll.get(i).getContent());
        }

    }

    @Test 
    void testDelete() {
        Message message = new Message("Test% Hello World !");
        
        messageDao.add(message);
        messageDao.delete(message);

        String sql = "SELECT * FROM Message WHERE id = ?";
        String id = String.valueOf(message.getId());
        Pair<ResultSet, Connection> result = QuerySql.querySelect(sql, id);
        ResultSet res = result.getKey();

        try {
            assertFalse(res.next());
            result.getValue().close();

        } catch (SQLException e) {
            System.out.println("Erreur testDelete MessageDao !");
            assertEquals(false, true);
        }
    }

    @AfterAll
    static void clean() {
        String sql = "DELETE FROM Message WHERE content LIKE 'Test%'";
        QuerySql.query(sql);
    }
}
