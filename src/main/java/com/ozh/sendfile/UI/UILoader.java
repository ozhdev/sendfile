package com.ozh.sendfile.UI;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javafx.fxml.FXML;
import java.io.IOException;

public class  UILoader <ChangeClazz> {

    private static final String UIFxmlPathHeader = "/com/ozh/sendfile/controllerUI/";
    protected static final String titleFxml = UIFxmlPathHeader +  "controllerTitle.fxml";
    private final  Logger systemLogger = LoggerFactory.getLogger(UILoader.class);

    public UILoader() {}

    protected boolean loadVBOXControllerUI(@NotNull String controllerPath, @NotNull VBox changeHbox,
                                        @NotNull Class<ChangeClazz> changeClazzClass)
            throws IOException
    {
        if (controllerPath.isEmpty()) {
            systemLogger.error("Lpad controller failure  invalid 'controllerPath' !");
            return false;
        }

        systemLogger.info("Load {}" , controllerPath);

            FXMLLoader fxmlLoader = new FXMLLoader(changeClazzClass.getResource(controllerPath));
            Node newViewNode = fxmlLoader.load();
            changeHbox.getChildren().setAll(newViewNode);
            systemLogger.info("Change {} controller success" , controllerPath);
            return true;
    }


    protected boolean loadHBOXControllerUI(@NotNull String controllerPath, @NotNull HBox changeHbox,
                                           @NotNull Class<ChangeClazz> changeClazzClass)
            throws IOException
    {
        if (controllerPath.isEmpty()) {
            systemLogger.error("Lpad controller failure  invalid 'controllerPath' !");
            return false;
        }

        systemLogger.info("Load {}" , controllerPath);

        FXMLLoader fxmlLoader = new FXMLLoader(changeClazzClass.getResource(controllerPath));
        Node newViewNode = fxmlLoader.load();
        changeHbox.getChildren().setAll(newViewNode);
        systemLogger.info("Change {} controller success" , controllerPath);
        return true;
    }

    @FXML
    public void handleMinimize () {}
    @FXML
    public void handleClose () {}
    @FXML
    public void handleFullScreen() {}

    @FXML
    protected Button minimizeButton;
    @FXML
    protected Button closeButton;
    @FXML
    protected Button fullScreenButton;


}
