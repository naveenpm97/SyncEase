package orderEase.scm.genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	
		public String toGetSystemDate() {
			Date d = new Date();
			return d.toString().replace(":", "_").replace("IST","");
			
		}
		
		public int toGetRandom() {
			Random r = new Random();
			return r.nextInt(1000);
		}
		
		public String toGenerateRandomAlphanumeric(int len) {
			
			String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789abcdefghijklmnopqrstuvwxyz";
			StringBuilder sb = new StringBuilder(len);
			for(int i=0;i<len;i++) {
				int index = (int) (alpha.length() * Math.random());
				sb.append(alpha.charAt(index));
			}
			return sb.toString();
		}
		
	}

