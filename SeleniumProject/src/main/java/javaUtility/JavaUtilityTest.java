package javaUtility;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtilityTest {
	public String getSystemDate() {
		Date dobj=new Date();
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		String date= sdf.format(dobj);
		return date;
	}
	
	/*
	 * public String getParticularDate(int days) { Date dobj=new Date();
	 * SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd"); Calendar
	 * cal=Calendar.getInstance(); cal.add(Calendar.DAY_OF_MONTH,days); String pdate
	 * = sdf.format(cal.getTime()); return pdate; }
	 */
	
	
		
		 public String getParticularDate(int days) 
		 {
			 Date d = new Date();
		 SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd"); 
		 sim.format(d);
		 
		 Calendar cal = Calendar.getInstance(); cal.add(Calendar.DATE, days); //
		 SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); 
		 return sim.format(cal.getTime()); }
	

	
	public int getRandomnum()
	{
		Random r=new Random();
		int randomnum = r.nextInt(1000);
		return randomnum;
	}
	

}
