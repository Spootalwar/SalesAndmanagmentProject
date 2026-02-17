package com.salesandinventory.fileutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class FileUtility {
	public String readdatafromproperty(String key) throws Throwable
	{
		FileInputStream fis1 =new FileInputStream("./configdata/commondata.properties");
		Properties p=new Properties();
		p.load(fis1);
		String data = p.getProperty(key);
		return data;
	}

}
