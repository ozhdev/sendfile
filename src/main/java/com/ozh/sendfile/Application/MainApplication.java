package com.ozh.sendfile.Application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class MainApplication extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader splashLoader = new FXMLLoader(getClass().getResource("/com/ozh/sendfile/main-view.fxml"));
        Scene splashScene = new Scene(splashLoader.load(), 1000 , 650);

        primaryStage.setTitle("sendFile");
        primaryStage.setScene(splashScene);
        primaryStage.show();
    }
}
