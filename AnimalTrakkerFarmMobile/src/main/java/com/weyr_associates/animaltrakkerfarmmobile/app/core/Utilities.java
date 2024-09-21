package com.weyr_associates.animaltrakkerfarmmobile.app.core;

import android.app.AlertDialog;
import android.app.AlertDialog.Builder;
import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import com.weyr_associates.animaltrakkerfarmmobile.R;
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.SystemDatabase;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Calendar;
import java.util.List;


/**
 * Write a description of class Utilities here.
 * 
 * @author ww 
 * em added the take note utility
 * @version 2014-05-11
 */
public class Utilities 
{
    public static int    JGREG        = 15 + 31*(10+12*1582);   // 15 October 1582
    public static double SECS_PER_DAY = 86400.0;
    public static double HALFSECOND   = 0.5;

    public static Spinner predefined_note_spinner01;
	public static Spinner predefined_note_spinner02;
	public static Spinner predefined_note_spinner03;
	public static Spinner predefined_note_spinner04;
	public static Spinner predefined_note_spinner05;
	public static List<String> predefined_notes;
	public int 		thisanimal_id;
	private static SystemDatabase dbh;
	public static Cursor 	cursor5;
	public static Object	crsr;
	static ArrayAdapter<String> dataAdapter;
	static String     	cmd;
    /**
     * Constructor for objects of class Utilities
     */
    public Utilities()
    {
    }

public static double toJulian( int[] ymd )
    {
    int year       = ymd[0]; // yyyy
    int month      = ymd[1]; // jan=1, feb=2,...
    int day        = ymd[2]; // 1 - 31
    int julianYear = year;
    
    if( year < 0 )  // 10 BCE => -10
        julianYear++;
    
    int julianMonth = month;
    
    if( month > 2 )
        julianMonth++;
    
    else
        {
        julianYear--;
        julianMonth += 13;
        }

    double julian = (Math.floor(365.25 * julianYear)
                    + Math.floor(30.6001*julianMonth) + day + 1720995.0);
    
    // Gregorian Calendar adopted Oct. 15, 1582 (2299161)
    if( day + 31 * (month + 12 * year) >= JGREG )
        {
        // change over to Gregorian calendar
        int ja  = (int)(0.01 * julianYear);
        julian += 2 - ja + (0.25 * ja);
        }
    
    return Math.floor(julian) - 0.5;    // start of civil day 0h UTC
    }

public double toJulianWithTime( int[] ymdhms )
   {
   double jd  = toJulian( ymdhms );
   int    hh  = ymdhms[3],
          mm  = ymdhms[4],
          ss  = ymdhms[5];
   return jd + (hh * 3600 + mm * 60 + ss) / SECS_PER_DAY;
   }


 /**
* Converts a Julian day to a calendar date
* ref :
* Numerical Recipes in C, 2nd ed., Cambridge University Press 1992
*/
public static int[] fromJulian( double injulian )
    {
    int    jalpha, ja, jb, jc, jd, je, year,month, day;
    double julian = injulian + (HALFSECOND / 86400.0);
    ja = (int) (julian + 0.5);
    
    if( ja >= JGREG )
        {    
        jalpha = (int) (((ja - 1867216) - 0.25) / 36524.25);
        ja = ja + 1 + jalpha - jalpha / 4;
        }

    jb    = ja + 1524;
    jc    = (int) (6680.0 + ((jb - 2439870) - 122.1) / 365.25);
    jd    = 365 * jc + jc / 4;
    je    = (int) ((jb - jd) / 30.6001);
    day   = jb - jd - (int) (30.6001 * je);
    month = je - 1;
    
    if( month > 12 )
        month = month - 12;
    
    year = jc - 4715;
    
    if( month > 2 )
        year--;
    
    if( year <= 0 )
        year--;

    return new int[] {year, month, day};
    }

public int[] fromJulianWithTime( double julian )
    {
    double jd = julian + (HALFSECOND / 86400.0);
    jd = Math.floor( julian + 0.5 ) - 0.5;
    double time = (julian + (HALFSECOND / 86400.0)) - jd;
    int[]  date = fromJulian( jd );
    int    secs = (int) Math.floor( SECS_PER_DAY * time );
    int    hrs  = secs / 3600;
    secs -= hrs * 3600;
    int mins = secs / 60;
    secs -= mins * 60;
    return new int[] { date[0], date[1], date[2], hrs, mins, secs };
    }


public static String TimeIs() {
	Calendar calendar = Calendar.getInstance();
    // 12 hour format
    //	int hour = cal.get(Calendar.HOUR);
    //  24 hour format
	int hourofday = calendar.get(Calendar.HOUR_OF_DAY);
	int minute = calendar.get(Calendar.MINUTE);
	int second = calendar.get(Calendar.SECOND);
	  
	return Make2Digits(hourofday) + ":" + Make2Digits(minute) + ":" + Make2Digits(second) ;
}
public static String TodayIs() {
		Calendar calendar = Calendar.getInstance();
		int day = calendar.get(Calendar.DAY_OF_MONTH);
		int month = calendar.get(Calendar.MONTH);
		int year = calendar.get(Calendar.YEAR);
		return year + "-" + Make2Digits(month + 1) + "-" +  Make2Digits(day) ;
	}
 public static String Make2Digits(int i) {
		if (i < 10) {
			return "0" + i;
		} else {
			return Integer.toString(i);
		}
	}
 public static String YearIs() {
		Calendar calendar = Calendar.getInstance();
		int year = calendar.get(Calendar.YEAR);
		return Integer.toString(year) ;
	}
 
 public static void alertDialogShow(Context context, String title, String message) {
		Builder builder = new Builder( context );
		builder.setMessage( message)
	           .setTitle( title );
		builder.setPositiveButton( R.string.ok, new DialogInterface.OnClickListener() {
	           public void onClick(DialogInterface dialog, int idx) {
	               // User clicked OK button 
	               }
	       });		
		AlertDialog dialog = builder.create();
		dialog.show();		 
 }
 
 public static double GetJulianDate(){
	 Calendar calendarDate = Calendar.getInstance();
	   int year = calendarDate.get(Calendar.YEAR);
	   int month = calendarDate.get(Calendar.MONTH) + 1;
	   int day = calendarDate.get(Calendar.DAY_OF_MONTH);
	   double hour = calendarDate.get(Calendar.HOUR_OF_DAY);
	   double minute = calendarDate.get(Calendar.MINUTE);
	   double second = calendarDate.get(Calendar.SECOND);
	   int isGregorianCal = 1;
	   int A;
	   int B;
	   int C;
	   int D;
	   double fraction = day + ((hour + (minute / 60) + (second / 60 / 60)) / 24);
	        
	   if (year < 1582)
	   {
	      isGregorianCal = 0;
	   }
	        
	   if (month < 3)
	   {
	      year = year - 1;
	      month = month + 12;
	   }

	   A = year / 100;
	   B = (2 - A + (A / 4)) * isGregorianCal;
	        
	   if (year < 0)
	   {
	      C = (int)((365.25 * year) - 0.75);
	   }
	   else
	   {
	      C = (int)(365.25 * year);
	   }
	        
	   D = (int)(30.6001 * (month + 1));
	   double JD = B + C + D + 1720994.5 + fraction;

	   return JD;
	}

	public static void copy(InputStream in, OutputStream out) throws IOException {
		// Transfer bytes from in to out
		byte[] buf = new byte[1024];
		int len;
		while ((len = in.read(buf)) > 0) {
			out.write(buf, 0, len);
		}
		out.flush();
		out.close();
		in.close();
	}
}
 
 