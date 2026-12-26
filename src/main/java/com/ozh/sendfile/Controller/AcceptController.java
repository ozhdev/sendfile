package com.ozh.sendfile.Controller;

import javafx.fxml.FXML;
import javafx.geometry.Pos;

import javax.swing.GroupLayout.Alignment;

import org.jetbrains.annotations.NotNull;

import com.ozh.sendfile.leaveAMessage;
import com.ozh.sendfile.leaveAMessageCool;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

@leaveAMessage
public class AcceptController {

    @FXML private Label fileListNumber;
    @FXML private VBox fileListBox;

    private static AcceptController acceptControllerInstance = new AcceptController();

    public static AcceptController getAcceptControllerInstance() {
        return acceptControllerInstance;
    }

    @FXML public void initialize() {
        acceptControllerInstance = this;
    }

    private String formatByte(long bytes)  {
        if (bytes < 1024) return bytes + " B";
        double bytesKB = bytes / 1024.0;
        if (bytesKB < 1024) return String.format("%.1f KB", bytesKB);
        double bytesMB = bytesKB / 1024.0;
        if (bytesMB < 1024) return String.format("%.1f MB", bytesMB);
        double bytesGB = bytesMB / 1024.0;
        return String.format("%.2f GB", bytesGB);
    }

    private void fileInfoToHBOX(@NotNull String fileName , long fileSize ,HBox targeHBox) 
    throws Exception {
        if (targeHBox == null) {
            throw new Exception("Invalid HBox controller.");
        }

        Label fileNameLabel = new Label();
        Label fileSizeLabel = new Label();

        fileNameLabel.setText(fileName);
        fileSizeLabel.setText(this.formatByte(fileSize));

        fileNameLabel.setStyle("-fx-text-fill: #FFFF; -fx-font-size: 15px; -fx-font-weight: bold;");
        fileSizeLabel.setStyle("-fx-text-fill: #FFFF; -fx-font-size: 15px; -fx-font-weight: bold;");
        Region spacerRegion = new Region();
        targeHBox.setHgrow(spacerRegion, Priority.ALWAYS);
        targeHBox.getChildren().addAll(fileNameLabel , spacerRegion , fileSizeLabel);
    }

    private HBox createNewHBOX() {
        HBox newHBox = new HBox(5.0);
        newHBox.setAlignment(Pos.CENTER_LEFT);
        return newHBox;         
    }    


    @leaveAMessageCool
    public void addAcceptFileHBOX(@NotNull String acceptFileName , long acceptFileSize) 
    throws Exception {
        HBox newAcceptBOX = this.createNewHBOX();
        this.fileInfoToHBOX(acceptFileName, acceptFileSize, newAcceptBOX);
        this.fileListBox.getChildren().addAll(newAcceptBOX);
    }

    @leaveAMessageCool
    public void clearAcceptFileHBOX() {
        this.fileListBox.getChildren().clear();
    }

    @leaveAMessageCool
    public void setAcceptFileNumber(int number) {
        fileListNumber.setText(String.valueOf(number));
    }

}
