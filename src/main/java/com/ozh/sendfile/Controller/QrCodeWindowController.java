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
    private ImageView qrCodeView;
    @FXML
    private Label urlLabel;

    private final Logger systemLogger = LoggerFactory.getLogger(QrCodeWindowController.class);


    @FXML
    public void initialize() {
    }

    public void initData(Image qrImage , String fullURLPath) {
        qrCodeView.setImage(qrImage);
        urlLabel.setText(fullURLPath);
    }

}
