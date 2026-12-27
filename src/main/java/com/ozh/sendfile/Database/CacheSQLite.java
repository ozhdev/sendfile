 package com.ozh.sendfile.Database;

import java.sql.Statement;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ozh.sendfile.Users.userApplicationConfigure;

public class CacheSQLite {
    private final static userApplicationConfigure userConf =
     userApplicationConfigure.getUserConfigure();
     private final String cacheDataBasePath = 
      Path.of(System.getProperty("user.home")) +
       userConf.getApplicationSQLiteCacahedPathDefault_gnu_linux() +
        userConf.getSqliteCacaheFileName();
        private final Path dBPath = Path.of(cacheDataBasePath);
        //TODO: suport Windows
        private final Logger sysLogger = LoggerFactory.getLogger(CacheSQLite.class);
        private static final CacheSQLite cacheSQLiteInstance = new CacheSQLite();
    private CacheSQLite() {}
    
    public static CacheSQLite getCachesqliteinstance() {
        return cacheSQLiteInstance;
    }

    public Connection openCacaheSQLite() throws SQLException {
        try {
            Files.createDirectories(dBPath.getParent());
        } catch (Exception e) {
            e.printStackTrace();
            sysLogger.error(e.getMessage());
            throw new RuntimeException(e);
        }

        return DriverManager.getConnection("jdbc:sqlite:" + this.dBPath);
    }

    public void initCacaheSQLite() {
        try (Connection connection = this.openCacaheSQLite();
            Statement statement = connection.createStatement()
        ) {
            statement.execute("""
            CREATE TABLE IF NOT EXISTS access_key (
                pcfetch_key TEXT PRIMARY KEY,
                created_at INTEGER NOT NULL,
                expires_at INTEGER,
                is_expires BOOLEAN
            )
            """);
            sysLogger.info("Initlized Cache database succes");
            sysLogger.info("Initlized path: {}" , this.dBPath.toString());
        } catch (SQLException e) {
            e.printStackTrace();
            sysLogger.error(e.getMessage());
            throw new RuntimeException(e);
        }
    }



}
