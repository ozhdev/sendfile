package com.ozh.sendfile.Controller;

import com.ozh.sendfile.Client.sbSpekClientCallback;
import com.ozh.sendfile.UI.UILoader;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import com.ozh.sendfile.Client.fetchSbSpeakClient;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class MainController extends UILoader<MainController> {

    @FXML
    private Button serverButton;
    @FXML
    private Button sendFileButton;
    @FXML
    private Button acceptButton;
    @FXML
    private Button settingButton;
    @FXML
    private Button aboutAppButton;
    @FXML
    private Label sbSpekText;
    @FXML
    private AnchorPane mainContent;
    @FXML
    private VBox titleBar;

    private final Map<String , Parent> cacheViewFXMLPage = new HashMap<>();
    private final fetchSbSpeakClient _fetchsbSpeakClient = new fetchSbSpeakClient();
    public static final Logger systemLogger = LoggerFactory.getLogger(MainController.class);

    public static class ViewPath {
        private static final String pathHeader = "/com/ozh/sendfile/main-view-page/";
        public static final String serverPath = pathHeader + "server.fxml";
        public static final String sendFilePath = pathHeader + "sendPage.fxml";
        public static final String acceptFilePath = pathHeader + "acceptPage.fxml";
        public static final String settingPath = pathHeader + "settingPage.fxml";
        public static final String aboutPath = pathHeader + "aboutPage.fxml";
    }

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

    public void initSbSpekText() {
        try {
            _fetchsbSpeakClient.fetchSbSpekContent(new sbSpekClientCallback() {
                @Override
                public void onSuccessFetch(String sbSpekContentText) throws IOException {
                    Platform.runLater(() -> sbSpekText.setText(sbSpekContentText));
                }

                @Override
                public void onFailureFetch(String errorMsgText) throws IOException {
                    Platform.runLater(() -> sbSpekText.setText(errorMsgText));
                }
            });
        } catch (IOException e) {
            systemLogger.error("Fetch 'sbSpekText' failure | {}" , e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private void initializeAllView() {
        this.switchViewPage(ViewPath.acceptFilePath);
        this.switchViewPage(ViewPath.sendFilePath);
        this.switchViewPage(ViewPath.aboutPath);
        this.switchViewPage(ViewPath.settingPath);
        this.switchViewPage(ViewPath.serverPath);
    }

    @FXML
    public void initialize() {

        loadTitleBar();
        initSbSpekText();
        initializeAllView();

        this.serverButton.setOnAction(event -> {
           systemLogger.info("Open Server page");
           this.switchViewPage(ViewPath.serverPath);
        });
        this.sendFileButton.setOnAction(event -> {
            systemLogger.info("Open send file page");
            this.switchViewPage(ViewPath.sendFilePath);
        });
        this.acceptButton.setOnAction(event -> {
            systemLogger.info("Open accept file page");
            this.switchViewPage(ViewPath.acceptFilePath);
        });
        this.aboutAppButton.setOnAction(event -> {
            systemLogger.info("Open about file page");
            this.switchViewPage(ViewPath.aboutPath);
        });
        this.settingButton.setOnAction(event -> {
            systemLogger.info("Open setting file page");
            this.switchViewPage(ViewPath.settingPath);
        });
    }

    private void switchViewPage(String viewPath) {
        try {

            //fetch cache VIEW
            Parent cacheView = this.cacheViewFXMLPage.get(viewPath);
            if (cacheView == null) {

                FXMLLoader changeLoader = new FXMLLoader(getClass().getResource(viewPath));
                cacheView = changeLoader.load();

                AnchorPane.setTopAnchor(cacheView, 0.0);
                AnchorPane.setBottomAnchor(cacheView, 0.0);
                AnchorPane.setLeftAnchor(cacheView, 0.0);
                AnchorPane.setRightAnchor(cacheView, 0.0);

                this.cacheViewFXMLPage.put(viewPath , cacheView);
                systemLogger.info("Change '{}' FXML view success", viewPath);
            } else {
                systemLogger.info("Change cache FXML view success");
            }
            mainContent.getChildren().setAll(cacheView);
            return;
        } catch (Exception e) {
            systemLogger.error("Change '{}' FXML view failed|ERROR: {}" , viewPath , e.getMessage());
            throw new RuntimeException(e);
        }
    }
}

