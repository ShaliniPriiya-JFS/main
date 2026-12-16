package com.oops;

public abstract class EmployeeService implements EmployeePortal{
	
	int empId;
	String eName;
	int sal;
	
	public EmployeeService(int emp,String eName,int marks) {
		this.empId=empId;
		this.eName=eName;
		this.sal=sal;		
	}
	
	public void addEmp() {
		System.out.println("employee added successfully");
		System.out.println("employee id:"+empId);
		System.out.println("employee name:"+eName);
		System.out.println("employee sal:"+sal);		
	}
	
	public void deleteEmp() {
		System.out.println("deleted an employee successfully");
		System.out.println("employee ID:"+empId);
	}
	
	public void checkSal() {
		System.out.println("the sal is:"+sal);
	}
	
	public void grantPromotion() {
		sal +=10000;
		System.out.println("Promotion granted Sucesssfully");
		System.out.println("updated sal is:"+sal);
	}
}
