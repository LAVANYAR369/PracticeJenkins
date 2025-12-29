package com.comcast.crm.generic.fileutility;

import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class Jsonfile {
	public String getDataFromJsonFile(String key) throws Throwable
	{
		FileReader fr=new FileReader("./datadriven.Json");
		JSONParser jp=new JSONParser();
		Object obj = jp.parse(fr);
		
		JSONObject map=(JSONObject)obj;
		String data=(String)map.get(key);
		return data;
		
	}

}
