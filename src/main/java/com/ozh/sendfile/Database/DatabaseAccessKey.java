package com.ozh.sendfile.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ozh.sendfile.Database.Model.AccessKey;

public class DatabaseAccessKey {

    private static final Logger systemLogger = LoggerFactory.getLogger(DatabaseAccessKey.class);
    public static class SQLiteAccessKeyCommand {

        public static final String insertKeyCommand =
         """
        INSERT INTO access_key 
        (pcfetch_key , created_at , expires_at , is_expires) 
            VALUES (?, ?, ? , ?)
        """;
        public static final String quertKeyCommand = 
        """
        SELECT pcfetch_key , created_at , expires_at , is_expires
            FROM access_key WHERE pcfetch_key = ?
        """;
        public static final String updateExpiresCommand = 
        """
        UPDATE access_key SET is_expires = ? 
            WHERE pcfetch_key = ?
        """;
    }

    public DatabaseAccessKey() {
    }

    public static boolean addFetchKey(AccessKey accessKeyDTO) throws SQLException {
        try (Connection cacheDnConnection = CacheSQLite
            .getCachesqliteinstance().openCacaheSQLite();
            PreparedStatement preparedStatement =
             cacheDnConnection.prepareStatement
             (SQLiteAccessKeyCommand.insertKeyCommand)
        ) {
            preparedStatement.setString(1, accessKeyDTO.getKeyText());
            preparedStatement.setLong(2, accessKeyDTO.getCreatedAt());
            preparedStatement.setLong(3, accessKeyDTO.getExpiresAt());
            preparedStatement.setBoolean(4, false);
            
            int insertRows = preparedStatement.executeUpdate();
            if (insertRows > 0) {
                return true;
            }
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            systemLogger.error(e.getMessage());
            throw new RuntimeException(e);           
        }
    }

    public static boolean updateExpires(String keyText) throws SQLException {
        try (Connection cacaheDbConnection = CacheSQLite
            .getCachesqliteinstance().openCacaheSQLite();
            PreparedStatement preparedStatement = 
            cacaheDbConnection.prepareStatement(SQLiteAccessKeyCommand
                .updateExpiresCommand
            )
        ) {
            preparedStatement.setBoolean(1, true);
            preparedStatement.setString(2, keyText);
            
            int updateRows = preparedStatement.executeUpdate();
            if (updateRows <= 0) {
                return false;
            }
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public static boolean isVerifyExpiresKey(AccessKey accessKeyDTO) {
        if (accessKeyDTO.getKeyText() == null) {return true;}
        if (System.currentTimeMillis() - accessKeyDTO.getCreatedAt() 
            > accessKeyDTO.getExpiresAt()) {
            accessKeyDTO.setExpires(true);

            return true;
        }
        accessKeyDTO.setExpires(false);
        return false;
    }

    public static AccessKey findFetchKey(@NotNull String keyText) throws SQLException {
        if (keyText.isEmpty() || keyText == null) {
            return new AccessKey(null, 
                0, 0, false
            );
        }
        try (Connection cacheDbConnection = CacheSQLite
            .getCachesqliteinstance().openCacaheSQLite();
            PreparedStatement preparedStatement = cacheDbConnection
            .prepareStatement(SQLiteAccessKeyCommand.quertKeyCommand)
        ) {
            preparedStatement.setString(1, keyText);
            
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return new AccessKey(
                        resultSet.getString("pcfetch_key"),
                        resultSet.getLong("created_at") ,
                        resultSet.getLong("expires_at"),
                        resultSet.getBoolean("is_expires") 
                    );                    
                } else {
                    return new AccessKey(null,
                        0, 0, false
                    );
                }
            } catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}
