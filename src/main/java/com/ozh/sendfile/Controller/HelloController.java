package com.ozh.sendfile.Controller;

import javafx.fxml.FXML;
import com.ozh.sendfile.UI.UILoader;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class HelloController extends UILoader <HelloController> {

    private final Logger systemLogger = LoggerFactory.getLogger(HelloController.class);
    @FXML
    private VBox titleBar;
    @FXML
    public void initialize() {
    }

}
