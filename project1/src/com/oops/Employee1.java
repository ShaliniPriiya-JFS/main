package com.oops;

public class Employee1 {
	
	int empId;
	String eName;
	
	Employee1(int empId,String eName){
		this.empId=empId;
		this.eName=eName;
}
	
	double calcSal() {
		return 0;
		
}
	
	void Display() {
		System.out.println("The employee id is:"+empId);
		System.out.println("The employee name is:"+eName);
		System.out.println("The sal is:"+calcSal());
	}
	
	public static void main(String[] args) {
		Employee1 e1=new PermanentEmp(101,"shal",300000,5000);	
		Employee1 e2 = new ContractEmployee(102, "PRII", 30000, 4000);		
		e1.Display();
		e2.Display();

	}

}
class PermanentEmp extends Employee1{
	double Bsal;
	double hra;
	PermanentEmp(int empId, String eName,double Bsal,double hra) {
		super(empId, eName);
		this.Bsal=Bsal;
		this.hra=hra;	
	}
	
	@Override
	double calcSal() {
		return Bsal+hra;
	}
		
}

class ContractEmployee extends Employee1{
	int hrs;
	int hrsRate;
	ContractEmployee(int empId, String eName,int hrs,int hrsRate) {
		super(empId, eName);
		this.hrs=hrs;
		this.hrsRate=hrsRate;
	}
	
	@Override
	double calcSal() {
		return hrs*hrsRate;
	}	

}
