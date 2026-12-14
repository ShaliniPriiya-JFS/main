package com.lang.fundamentals;

public class Employee {
	String empName;
	int empId;
	String designation;
	String dept;
	int sal;
	String remoteLoc;
	static String comName = "Suntech";
	static String compLoc = "Hi-Tech city";
	
	static {
		System.out.println("welcome to sun tech solutions! Employee HRMS portal");
		System.out.println("*************************************************"
				+ "");
	}
	
	void dispEmpDetails() {
		System.out.println("name of the employee :"+empName);
		System.out.println("id of the employee   : "+empId);
		System.out.println("designation of the emp:"+designation);
		System.out.println("department of the employee:"+dept);
		System.out.println("salary of the employee :"+sal);
		System.out.println("llocation of the employee:"+remoteLoc);
		System.out.println("name of the comapny      :"+comName);
		System.out.println("location of the employee :"+compLoc);
	}
	
	void promoteEmp() {
		designation = "Team Lead";	
		System.out.println("updated designation is  :"+designation);
	}
	
	void updateSal() {
		sal += 5000;
		System.out.println("updated sal is     :"+sal);
	}
	void updateEmpLoc() {
		remoteLoc = "chennai";
		System.out.println("updated emp loc is    :"+remoteLoc);	
	}
	

	public static void main(String[] args) {
		Employee e1 = new Employee();
		e1.empName = "shalini";
		e1.empId=101;
		e1.designation = "developer";
		e1.dept = "coders";
		e1.sal = 40000;
		e1.remoteLoc = "hyd";
		e1.dispEmpDetails();
		System.out.println("*************************************************");
		e1.promoteEmp();
		e1.updateSal();
		e1.updateEmpLoc();
		System.out.println("*************************************************");

		
		Employee e2 = new Employee();
		e2.empName = "priya";
		e2.empId=102;
		e2.designation = "Testing";
		e2.dept = "testers";
		e2.sal = 46000;
		e2.remoteLoc = "hyd";
		e2.dispEmpDetails();
		System.out.println("*************************************************");
		e2.promoteEmp();
		e2.updateSal();
		e2.updateEmpLoc();
		System.out.println("*************************************************");

		
		

	}

}
