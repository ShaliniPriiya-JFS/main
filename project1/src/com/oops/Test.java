package com.oops;

public class Test {

	public static void main(String[] args) {
		UpiPayment u1 = new UpiPayment();
		u1.displayMessage();
		u1.upiDetails("100sdggKK");;
		System.out.println("********************************");
		
		CreditCardPayment c1 = new CreditCardPayment();
		c1.displayMessage();
		c1.creditCardDetails("12SH689");
		System.out.println("********************************");

		NetBanking n = new NetBanking();
		n.displayMessage();
		n.NetBankingDetails("1HSAI");
		System.out.println("********************************");


	}

}
