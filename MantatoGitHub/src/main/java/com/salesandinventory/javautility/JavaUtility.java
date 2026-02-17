package com.salesandinventory.javautility;

import java.util.Random;

public class JavaUtility {
	public long getrandomphone()
	{
		Random r1 = new Random();

	    long pn = 1000000000L + 
	                  (long)(r1.nextDouble() * 9000000000L);
	    return pn;
	    
	}
	public int getrandomnumber(int n)
	{
		Random r=new Random(n);
		int n1 = r.nextInt();
		return n1;
	}
	 public int getRandom4DigitNumber() {
	        Random random = new Random();
	        return 1000 + random.nextInt(9000);
	    }
}
