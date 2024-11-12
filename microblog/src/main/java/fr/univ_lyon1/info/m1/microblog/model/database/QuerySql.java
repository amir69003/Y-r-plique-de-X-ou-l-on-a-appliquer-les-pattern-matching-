package fr.univ_lyon1.info.m1.microblog.model.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Class to execute a query on the database.
 */
public final class QuerySql {
    private QuerySql() { }

    /**
     * Function to execute the command in parameter.
     * @param sql sql query
     */
    public static void query(final String sql) {
        Connection connection;
        try {
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection(
                "jdbc:sqlite:src/main/resources/database.db"
            );
            Statement stmt = connection.createStatement();
            stmt.executeUpdate(sql);
            connection.close();
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Erreur : " + e);
        }
    }
}
