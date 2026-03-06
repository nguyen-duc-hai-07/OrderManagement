package dbutil;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;

public class DBConnectionPool {
    private HikariDataSource dataSource;
    private final String URL = "jdbc:postgresql://localhost:2310/order";
    private final String USER = "postgres";
    private final String PASSWORD = "123456";
    private static DBConnectionPool instance = new DBConnectionPool();

    private DBConnectionPool() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(URL);
        config.setUsername(USER);
        config.setPassword(PASSWORD);
        config.setMaximumPoolSize(10);
        config.setConnectionTimeout(10000);
        config.setIdleTimeout(60000);
        config.setAutoCommit(false);
        dataSource = new HikariDataSource(config);
    }

    public static DBConnectionPool getInstance() {
        return instance;
    }

    public Connection getConnection() throws Exception {
        return dataSource.getConnection();
    }
}
