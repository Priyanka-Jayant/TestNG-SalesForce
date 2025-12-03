package com.training.salesforceutilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class SalesforcePropertiefile {
	
	static FileInputStream fileinputstream;
	public String GetProperty(String key) {
		String filepath="properties\\salesforceapplication.properties";
		try {
			fileinputstream=new FileInputStream(filepath);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Properties prop=new Properties();
		try {
			prop.load(fileinputstream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String value=prop.getProperty(key);
		return value;
	}
	
}

