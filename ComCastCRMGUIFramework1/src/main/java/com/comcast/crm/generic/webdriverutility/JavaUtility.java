package com.comcast.crm.generic.webdriverutility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	public String randomInt;
	public int getRandomNumber() {
		Random random=new Random();
	int randomnumber	=random.nextInt(5000);
	return randomnumber;
		
	}
public String getSystemDateYYYYDDMM() {
	Date dateObj=new Date();
	SimpleDateFormat sif=new SimpleDateFormat ("yyyy-MM-dd");
	String date=sif.format(dateObj);
	
	return date;
}
 public String getRequiredDateYYYYDDMM(int days) {
	 Date dateObj=new Date();
		SimpleDateFormat sif=new SimpleDateFormat ("yyyy-MM-dd");
		sif.format(dateObj);
	Calendar cal=sif.getCalendar();
	cal.add(Calendar.DAY_OF_MONTH,days);
	String reDate=sif.format(cal.getTime());
	return reDate;
		
}
}
