package com.ninza.hrm.api.genericutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

/**
 * 
 * @author thiru
 * 
 */
public class FileUtility {
	/**
	 * used to read the data from properties file based on Key
	 * @param key
	 * @return
	 * @throws Throwable 
	 */
	public String getDataFromPropertiesFile(String key) throws Throwable {
		
		FileInputStream fis = new FileInputStream("./config_env_data/configEnvdata.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		String data = pobj.getProperty(key);
		return data;
	}

}
