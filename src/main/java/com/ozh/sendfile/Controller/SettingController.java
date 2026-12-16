package com.ozh.sendfile.Controller;

import javafx.scene.control.Button;
import javafx.scene.control.TextField;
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
	
	private final Logger systemLogger =
			LoggerFactory.getLogger(SettingController.class);
	private final userApplicationConfigure userConfigureInstance 
		= userApplicationConfigure.getUserConfigure(); 
	
	@FXML
	public void initialize() {
		applySettingButton.setOnAction(event -> {
			applySettingHandle();
		});
		
		defaultSettingButton.setOnAction(event->{
			defaultSettingHandle();
		});
	}
	
	private void applySettingDownloadsPath() {
		if (this.settingDownloadPathTextField.getText().isEmpty()) {
			if (this.userConfigureInstance.savesPathconfigured) {
				return;
			} else {
				this.userConfigureInstance.setUserCongiureSavesPathDefault();
			}
			return;
		}
		
		userConfigureInstance.setUserConfigureSavesPath(
				this.settingDownloadPathTextField.getText()
		);
		
		systemLogger.info("Change path {} success" ,
				this.settingDownloadPathTextField.getText()
		);
		
		applySettingButton.setText("更改成功!");
		this.settingDownloadPathTextField.clear();
	}
	
	private void applySettingHandle() {
		applySettingDownloadsPath();		
	}
	
	private void defaultSettingHandle() {
		userConfigureInstance.setUserCongiureSavesPathDefault();
	}
	
	
}
