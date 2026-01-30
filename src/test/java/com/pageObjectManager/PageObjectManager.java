package com.pageObjectManager;

import com.pageObjectModel.LoginPageObjectModules;
import com.utility.FileReaderManager;

public class PageObjectManager {
	
	
	private FileReaderManager fileReaderManager;
	private LoginPageObjectModules loginPageModule;

	
	public FileReaderManager getFileReaderManager() {
		if(fileReaderManager == null) {
			fileReaderManager = new FileReaderManager();
		}
		return fileReaderManager;
	}

	public LoginPageObjectModules getLoginPageModule() {
		if(loginPageModule == null) {
			loginPageModule = new LoginPageObjectModules();
		}
		return loginPageModule;
	}
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	

}
