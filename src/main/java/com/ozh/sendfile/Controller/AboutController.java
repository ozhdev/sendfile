package com.ozh.sendfile.Controller;
import javafx.scene.control.Label;

import com.ozh.sendfile.ApplicationInfo;

import javafx.fxml.FXML;

public class AboutController {

    @FXML
    private Label appVersion;
    @FXML
    private Label appName;
    @FXML
    private Label appAuther;

    private final static ApplicationInfo APPLICATION_INFO = ApplicationInfo.getApplicionInfo();

    @FXML
    private void initialize() {
        appVersion.setText(APPLICATION_INFO.getCurrentAppVersion());
        appAuther.setText(APPLICATION_INFO.getAppAuther());
        appName.setText(APPLICATION_INFO.getAppName());
    }
}
