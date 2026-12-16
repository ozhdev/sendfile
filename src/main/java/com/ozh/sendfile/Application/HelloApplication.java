package com.ozh.sendfile.Application;

import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.ozh.sendfile.Fonts.FontsLoader;
import java.io.IOException;

import javafx.stage.StageStyle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HelloApplication extends Application {

    private static final Logger systemLogger = LoggerFactory.getLogger(HelloApplication.class);

    @Override
    public void start(Stage stage) throws IOException
    {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/ozh/sendfile/hello-view.fxml"));
        FontsLoader.loadFontPath(HelloApplication.class , FontsLoader.nerdFontPath);
        FontsLoader.loadFontPath(HelloApplication.class, FontsLoader.orbitronFontPath);
        Scene scene = new Scene(fxmlLoader.load(), 840, 540);

        stage.initStyle(StageStyle.UNDECORATED);
        stage.setTitle("欢迎使用sendFile!");
        stage.setScene(scene);
        stage.show();

        Task<Void> initApplicationTask = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                Thread.sleep(2500);
                return null;
            }
        };

        initApplicationTask.setOnSucceeded(event -> {
            try {
                MainApplication mainApplication = new MainApplication();
                mainApplication.start(stage);
                systemLogger.info("Loading Main windows success");
            } catch (Exception e) {
                systemLogger.error("Loading windows error {} " , e.getMessage());
                throw new RuntimeException(e);
            }
        });

        new Thread(initApplicationTask).start();
    }
}