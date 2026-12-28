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
        private Path dBPath;
        //TODO: suport Windows
        private final Logger sysLogger = LoggerFactory.getLogger(CacheSQLite.class);
        private static final CacheSQLite cacheSQLiteInstance = new CacheSQLite();

        public void InitlizedPath() {

            Path cacheDataBasePath;

            if (userConf.cacheSQLitePathConfigured) {
                cacheDataBasePath = Path.of(userConf.getUserConfigureCachePath());
                dBPath = cacheDataBasePath.resolve(userConf.getSqliteCacaheFileName());
                return;
            }

            String currentSys = System.getProperty("os.name")
                .toLowerCase();
                if (currentSys.contains("win")) {
                    //Create windows path
                    cacheDataBasePath = Path.of(
                        userConf.getUserhome() +
                        userConf.getApplicationSQLiteCachedPathDefault_win()
                    );                
                    dBPath = cacheDataBasePath.resolve(userConf.getSqliteCacaheFileName());
                    return;
                }
                if (currentSys.contains("linux")) {
                    //Create linux path
                    cacheDataBasePath = Path.of(
                        userConf.getUserhome() +
                        userConf.getApplicationSQLiteCachedPathDefault_gnu_linux()
                    );
                    sysLogger.debug(userConf.getSqliteCacaheFileName());
                    dBPath = cacheDataBasePath.resolve(userConf.getSqliteCacaheFileName());
                    return;
                } else {
                    sysLogger.error("Not found your system.");
                    return;
                }
        }

    private CacheSQLite() {}
    
    public static CacheSQLite getCachesqliteinstance() {
        return cacheSQLiteInstance;
    }

    public Connection openCacaheSQLite() throws SQLException {
        try {
            sysLogger.debug("Open path {}" , dBPath.toString());
            Files.createDirectories(dBPath.getParent());
        } catch (Exception e) {
            e.printStackTrace();
            sysLogger.error(e.getMessage());
            throw new RuntimeException(e);
        }

        return DriverManager.getConnection("jdbc:sqlite:" + this.dBPath);
    }

    public void initCacaheSQLite() {
        this.InitlizedPath();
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
