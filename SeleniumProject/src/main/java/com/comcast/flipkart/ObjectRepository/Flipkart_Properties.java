package com.comcast.flipkart.ObjectRepository;

import java.io.FileInputStream;
import java.util.Properties;

public class Flipkart_Properties {
public String readDataFromProperties(String key) throws Throwable
{
	FileInputStream fis=new FileInputStream("./Commondata/Flipkart_Login_page_Details.properties");
	Properties p=new Properties();
	p.load(fis);
	String data=p.getProperty(key);
	return data;
	
}

}
