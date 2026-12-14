package com.lang.fundamentals;

public class DigitalWatch {
	String brandName;
	String watchType;
	int hrs;
	int mins;
	int secs;
	int price;
	String presentTime;
	
	void displayTime() {
		presentTime = hrs+":"+mins+":"+secs;
		System.out.println("The present time is  :"+presentTime);
	}
	void disWatchDetails() {
		System.out.println("name of the brand is   :"+brandName);
		System.out.println("type of the watch is   :"+watchType);
		System.out.println("time in hrs              :"+hrs);
		System.out.println("time in mins              :"+mins
				);
		System.out.println("time in secs             :"+secs);
		System.out.println("price of the watch is     :"+price);
	}
	
	void updateHr() {
		hrs++;
	}
	void updateMins() {
		updateHr();
		mins +=5;
		System.out.println("**********time changed**************");
		System.out.println("the chamged time is   :"+ hrs+":"+mins+":"+secs);
	}
	
	

	public static void main(String[] args) {
		 DigitalWatch d1 = new  DigitalWatch();
		 d1.brandName = "titan";
		 d1.watchType = "metallic";
		 d1.hrs = 11;
		 d1.mins=05;
		 d1.secs = 10;
		 d1.price = 10000;
		 d1.displayTime();
		 d1.disWatchDetails();
		 d1.updateMins();
		 System.out.println("***********************************************");
		 
		 DigitalWatch d2 = new  DigitalWatch();
		 d2.brandName = "NervFit Orion S1";
		 d2.watchType = "metallic";
		 d2.hrs = 12;
		 d2.mins=05;
		 d2.secs = 10;
		 d2.price = 3700;
		 d2.displayTime();
		 d2.disWatchDetails();
		 d2.updateMins();
		 
	}

}
