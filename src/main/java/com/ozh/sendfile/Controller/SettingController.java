package com.ozh.sendfile.Controller;

import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.util.Duration;
import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.event.EventHandler;
import javafx.fxml.FXML;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ozh.sendfile.leaveAMessageCool;
import com.ozh.sendfile.Users.userApplicationConfigure;

@leaveAMessageCool
public class SettingController {
	
	@FXML private TextField settingDownloadPathTextField;
	@FXML private Button applySettingButton;
	@FXML private Button defaultSettingButton;
	@FXML private TextField settingCacheSQLitePathTextField;
	@FXML private TextField settingCustomExpiredTTL;
	
	private final Logger systemLogger =
			LoggerFactory.getLogger(SettingController.class);

	private final userApplicationConfigure userConfigureInstance 
		= userApplicationConfigure.getUserConfigure(); 
	
	@FXML
	public void initialize() {

		this.settingCustomExpiredTTL.setTextFormatter(
			new TextFormatter<String>(change -> {
				String newText = change.getControlNewText();
				return (newText.matches("\\d*")
				 && newText.length() <= 6)? change : null;	
			})
		);

		applySettingButton.setOnAction(event -> {
			applySettingHandle();
		});
		
		defaultSettingButton.setOnAction(event->{
			defaultSettingHandle();
		});

	}
	
	private void setFetchKeyExpired() {
		if (this.settingCustomExpiredTTL.getText().isEmpty()) {
			if (this.userConfigureInstance.isCustomFetchComputerFileKey) {
				return;
			} else {
				this.userConfigureInstance.isCustomFetchComputerFileKey = false;
			}
		} else {
			this.userConfigureInstance.isCustomFetchComputerFileKey = true;
			userConfigureInstance.setUserCongiureExpiresTTL(
				Long.valueOf(this.settingCustomExpiredTTL.getText()) * 3600_000L
			);
		}
	}

	private void setCacheSQLitePath() {
		if (this.settingCacheSQLitePathTextField.getText().isEmpty()) {
			if (this.userConfigureInstance.cacheSQLitePathConfigured) {
				return;
			} else {
				this.userConfigureInstance.cacheSQLitePathConfigured = false;
			}
		} else {
			this.userConfigureInstance.cacheSQLitePathConfigured = true;
			userConfigureInstance.setUserConfigureCachePath(
				this.settingCacheSQLitePathTextField.getText()
			);
		}
	}

	private void setDownloadPath() {
		if (this.settingDownloadPathTextField.getText().isEmpty()) {
			if (this.userConfigureInstance.savesPathconfigured) {
				return;
			} else {
				this.userConfigureInstance.setUserCongiureSavesPathDefault();
			}
		} else {
			this.userConfigureInstance.savesPathconfigured = true;
			userConfigureInstance.setUserConfigureSavesPath(
					this.settingDownloadPathTextField.getText()
			);
		}
	}

	private void applySetting() {
		setFetchKeyExpired();
		setCacheSQLitePath();
		setDownloadPath();

		this.applySettingButton.setText("更改成功!");
		PauseTransition pauseTransition = new PauseTransition(Duration.seconds(3));
		pauseTransition.setOnFinished(e -> this.applySettingButton.setText("保存并应用更改"));
		pauseTransition.play();
	}
	
	private void applySettingHandle() {
		applySetting();
	}
	
	private void defaultSettingHandle() {
		userConfigureInstance.setUserCongiureSavesPathDefault();
		userConfigureInstance.cacheSQLitePathConfigured = false;
		userConfigureInstance.isCustomFetchComputerFileKey = false;
		this.settingCustomExpiredTTL.clear();
		this.settingCacheSQLitePathTextField.clear();
		this.settingDownloadPathTextField.clear();
	}
	
	
}
