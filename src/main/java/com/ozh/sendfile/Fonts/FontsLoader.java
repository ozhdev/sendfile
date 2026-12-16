package com.ozh.sendfile.Fonts;

import java.io.InputStream;

import javafx.scene.text.Font;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FontsLoader {
    public static final String nerdFontPath = "/com/ozh/sendfile/fonts/JetBrainsMonoNerdFont-Bold.ttf";
    public static  final String orbitronFontPath = "/com/ozh/sendfile/fonts/orbitron.ttf";

    private static final Logger systemLogger = LoggerFactory.getLogger(FontsLoader.class);
    public static void loadFontPath(Class<?> loadClazz , String pathFont) {
        try (InputStream isLoadStream = loadClazz.getResourceAsStream(pathFont);) {
            if (isLoadStream == null) {
                systemLogger.error("Not found {} file!", pathFont);
                return;
            }
            Font _loadFont = Font.loadFont(isLoadStream , 12.0);
            systemLogger.info("{} load success" , pathFont);
        } catch (Exception e) {
            systemLogger.error("Load error: {}" , e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
