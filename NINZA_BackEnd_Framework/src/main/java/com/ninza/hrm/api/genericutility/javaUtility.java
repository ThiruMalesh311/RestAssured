package com.ninza.hrm.api.genericutility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

/**
 * 
 * @author thiru
 * 
 */
public class javaUtility {
   /**
    * 
    * get the random number , in the range of 0-5000
    * @return
    * 
    */
	public int getRandomNumber() {
		
		Random random= new Random();
		int ranDomNumber = random.nextInt(5000);
		return ranDomNumber;
	}
	
	/**
	 * get the system data based on YYYY-DD-MM format
	 * @return
	 */
	//Method -2
		//to get System Date //to capture current date
		public String getSystemDateYYYYDDMM() {
			Date dateobj=new Date();

			SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
			String date = sdf.format(dateobj);
			return date;
		}
		//Method -3   //to capture previous date ("-") to capture future date("+")
		//to get start date and end date
		public String getRequriedDateYYYYDDMM(int days) {

			Date dateobj=new Date();
			SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
			sim.format(dateobj);

			Calendar cal=sim.getCalendar();
			cal.add(Calendar.DAY_OF_MONTH, days);
			String reqDate = sim.format(cal.getTime());
			return reqDate;
		}
	}

