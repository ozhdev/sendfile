package com.ozh.sendfile.Controller;

import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.embed.swing.SwingFXUtils;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import com.ozh.sendfile.AOP.UnfinishedMethodProxy;
import com.ozh.sendfile.Controller.QrCodeWindowController;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.WritableImage;
import javafx.stage.Stage;
import java.net.SocketException;
import javafx.stage.StageStyle;
import javafx.util.Duration;
import javafx.embed.swing.SwingFXUtils;
import java.io.IOException;
import java.awt.image.BufferedImage;
import java.net.NetworkInterface;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.ozh.sendfile.QRCode.qrCodeGenerate;
import com.ozh.sendfile.Model.userServerInfoData;
import com.ozh.sendfile.webServer.fileWebServerLauncher;

public class ServerController {
    @FXML
    private Label currentStatus;
    @FXML
    private TextField userInputHost;
    @FXML
    private TextField userInputPort;

    private Stage QRCodeStag;
    private boolean isLauncher = false;
    private fileWebServerLauncher serverLauncher;
    private final userServerInfoData userServerInfoDTO = new userServerInfoData();
    private final Logger systemLogger = LoggerFactory.getLogger(ServerController.class);

    public static String getLocalIp() throws SocketException {
        var interfaces = NetworkInterface.getNetworkInterfaces();
        while (interfaces.hasMoreElements()) {
            var ni = interfaces.nextElement();
            if (ni.isLoopback() || !ni.isUp()) continue;
            var addrs = ni.getInetAddresses();
            while (addrs.hasMoreElements()) {
                var addr = addrs.nextElement();
                if (addr instanceof java.net.Inet4Address && !addr.isLoopbackAddress()) {
                    return addr.getHostAddress();
                }
            }
        }
        return "127.0.0.1";
    }

    private String generateFullURLPath() {
        try {
            String fullPath = "http://" +
                    getLocalIp() + ":" +
                    userServerInfoDTO.getUserServerPORT();
            return fullPath;
        } catch (SocketException e) {
            systemLogger.warn("Get localIp failure| {}", e.getMessage());
            return "http://127.0.0.1:8080";
        }
    }

    private void openQRCodeWindow(WritableImage qrImage) {

        if (QRCodeStag != null && QRCodeStag.isShowing()) {
            QRCodeStag.toFront();
            return;
        }

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/com/ozh/sendfile/qrCodeWindow.fxml")
        );
        Parent Root = null;
        try {
            Root = fxmlLoader.load();
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
        QRCodeStag = new Stage();
        QRCodeStag.setTitle(generateFullURLPath() + "QRCode");
        QrCodeWindowController QRCodeController = fxmlLoader.getController();
        QRCodeController.initData(qrImage, generateFullURLPath());
        QRCodeStag.setScene(new Scene(Root , 500 , 500));
        QRCodeStag.show();
    }

    @FXML
    public void getQRCodeHandler () {
        if (isLauncher) {
            String fullURLPath = generateFullURLPath();
            qrCodeGenerate _qrCodeGenerate = new qrCodeGenerate(fullURLPath , 200 , 200);
            try {
                BufferedImage awtImage = _qrCodeGenerate.generateQRCodeBufferImage();
                openQRCodeWindow(SwingFXUtils.toFXImage(awtImage , null));
            } catch (Exception e) {
                systemLogger.error("Generate QRCode failure| {}", e.getMessage());
                currentStatus.setText("Generate QRCode failure|" + e.getMessage());
            }
        } else {
            currentStatus.setText("还未启动!");
            systemLogger.error("User get WebQRCode failure| Server not launcher");
            return;
        }
    }

    @FXML
    public void launcherHandler() {
        if (!isLauncher) {
            isLauncher = true;
            systemLogger.info("User launcher web server");
            currentStatus.setText("启动中，请稍后");
            userServerInfoDTO.setUserServerHOST(userInputHost.getText());
            if (userInputPort.getText().isEmpty()) {
                userServerInfoDTO.setUserServerPORT(8080);
            } else {
                userServerInfoDTO.setUserServerPORT(Integer.parseInt(userInputPort.getText().trim()));
            }

            serverLauncher = new fileWebServerLauncher(userServerInfoDTO.userServerHOST , userServerInfoDTO.userServerPORT);
            fileWebServerLauncher.fileWebServerConfig webServerConfig = new fileWebServerLauncher.fileWebServerConfig();
            webServerConfig.setConfigThreadNumber(5);
            serverLauncher.setServerConfig(webServerConfig);

            Thread serverThread = new Thread(() -> {
                try {
                    serverLauncher.launcherWebServer();
                    Platform.runLater(() -> currentStatus.setText("运行中"));
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } , "WebServer-Thread");
            serverThread.setDaemon(true);
            serverThread.start();
        } else {
            currentStatus.setText("请勿重复点击");
            PauseTransition pauseTransition = new PauseTransition(Duration.seconds(2));
            pauseTransition.setOnFinished(e -> currentStatus.setText("运行中"));
            pauseTransition.play();
            return;
        }

        currentStatus.setText("运行中");

    }

    @FXML
    public void closeHandler() {
        if (isLauncher) {
            isLauncher = false;
            systemLogger.info("User close web server");
            currentStatus.setText("未开启");
            serverLauncher.closeWebServer();
            return;
        }

        currentStatus.setText("无法关闭,未启动");
    }


}
