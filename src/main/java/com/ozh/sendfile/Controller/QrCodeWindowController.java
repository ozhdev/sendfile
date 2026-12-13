package com.ozh.sendfile.Controller;

import com.ozh.sendfile.UI.UILoader;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;


public class QrCodeWindowController extends UILoader {
    public QrCodeWindowController() {}

    @FXML
    private VBox titleBar;
    @FXML
    private ImageView qrCodeView;
    @FXML
    private Label urlLabel;

    private final Logger systemLogger = LoggerFactory.getLogger(QrCodeWindowController.class);

    public void loadTitleBar() {
        try {
            boolean isLoadSuccess = loadVBOXControllerUI(titleFxml , titleBar , MainController.class);
            if (isLoadSuccess) {
                systemLogger.info("Load titleBar success");
                return;
            }
            systemLogger.info("Load titleBar failure");
        } catch (RuntimeException | IOException e) {
            systemLogger.error("Load titleBar failure| {}" , e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void initialize() {
        loadTitleBar();
    }

    public void initData(Image qrImage , String fullURLPath) {
        qrCodeView.setImage(qrImage);
        urlLabel.setText(fullURLPath);
    }

}
