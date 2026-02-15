package com.util;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class PropertyLoader {
	static Properties properties = null;
	static String resourcePath = null;

	/**
	 * Prevent anyone to create an instance of this class. All constant variables
	 * should have accessed through static way.
	 */
	private PropertyLoader() {
		// Nothing
	}

	static {
		try {
			properties = new Properties();
			resourcePath = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main"
					+ File.separator + "resources" + File.separator + "env.properties";
			FileInputStream fis = new FileInputStream(resourcePath);
			properties.load(fis);
		} catch (Exception ex) {
			System.out.println("Exception occured while reading the property file due to " + ex.getMessage());
		}
	}
	public static String getPropertyByName(String key) {
		String value = null;
		value = properties.getProperty(key);
		return value;
	}

}
