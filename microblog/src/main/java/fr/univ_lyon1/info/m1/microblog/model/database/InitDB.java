package fr.univ_lyon1.info.m1.microblog.model.database;

/**
 * Class that creates all tables if they do not exist in the database.
 */
public class InitDB {
    /** Base builder. */
    public InitDB() {
        createStrategyTable();
        createUserTable();
        createMessageTable();
        createMessageDataTable();
    }

    private void createStrategyTable() {
        String sql = "CREATE TABLE IF NOT EXISTS Strategys (" 
            + "strategy TEXT PRIMARY KEY)";
        QuerySql.query(sql);
    }

    private void createUserTable() {
        String sql = "CREATE TABLE IF NOT EXISTS Users (" 
            + "id TEXT PRIMARY KEY," 
            + "strategy_id TEXT," 
            + "FOREIGN KEY (strategy_id) REFERENCES Strategys(strategy) ON DELETE SET NULL)";
        QuerySql.query(sql);
    }

    private void createMessageTable() {
        String sql = "CREATE TABLE IF NOT EXISTS Message ("
            + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
            + "content TEXT," 
            + "date DATE)";
        QuerySql.query(sql);
    }

    private void createMessageDataTable() {
        String sql = "CREATE TABLE IF NOT EXISTS MessageData (" 
            + "user_id TEXT,"  
            + "message_id INTEGER," 
            + "bookmarked BOOLEAN," 
            + "score INTEGER," 
            + "words TEXT," 
            + "PRIMARY KEY (user_id, message_id)," 
            + "FOREIGN KEY (user_id) REFERENCES Users(id) ON DELETE CASCADE," 
            + "FOREIGN KEY (message_id) REFERENCES Message(id) ON DELETE CASCADE)";
        QuerySql.query(sql);
    }
}
