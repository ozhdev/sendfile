package com.ozh.sendfile.Controller;

import com.ozh.sendfile.UI.UILoader;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.stage.Window;

public class TitleBarController extends UILoader<TitleBarController> {
    public TitleBarController() {}

    @FXML
    private HBox Bar;

    private double xOffSet = 0;
    private double yOffSet = 0;

    @FXML
    public void initialize() {

        Bar.setOnMousePressed(event -> {
            xOffSet = event.getSceneX();
            yOffSet = event.getSceneY();
        });

        Bar.setOnMouseDragged(event -> {
            Window currentWindow = Bar.getScene().getWindow();
            currentWindow.setX(event.getScreenX() - xOffSet);
            currentWindow.setY(event.getScreenY() - yOffSet);
            event.consume();
        });

        minimizeButton.setOnAction(event -> {
            handleMinimize();
        });

        fullScreenButton.setOnAction(event -> {
            handleFullScreen();
        });

        closeButton.setOnAction(event -> {
            handleClose();
        });

        Bar.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                Window currentWindow = Bar.getScene().getWindow();
                if (currentWindow instanceof Stage) {
                    Stage stage = ((Stage) currentWindow);
                    if (!stage.isMaximized()) {
                        stage.setMaximized(true);
                    }else
                    {
                        stage.setMaximized(false);
                    }
                }
            }
        });
    }

    @Override @FXML
    public void handleMinimize() {
        Stage buttonStage = (Stage)minimizeButton.getScene().getWindow();
        buttonStage.setIconified(true);
    }

    @Override @FXML
    public void handleClose() {
        System.exit(0);
    }

    @Override @FXML
    public void handleFullScreen() {
        Stage buttonStage = (Stage)fullScreenButton.getScene().getWindow();
        if (!buttonStage.isFullScreen()) {
            buttonStage.setFullScreen(true);
        }else {
            buttonStage.setFullScreen(false);
        }
    }
}
