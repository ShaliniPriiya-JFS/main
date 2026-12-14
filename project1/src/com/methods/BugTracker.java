package com.methods;

public class BugTracker{
	
	String bugId;
	String applicationName;
	String bugTitle;
	String severity; 
	String priority; 
	String status;
	String assignedDeveloper;
	
	String getbugId() {
		return bugId;
	}
	
	String getApplicationName() {
		return applicationName;
	}
	
	String getBugTitle() {
		return bugTitle;
	}
	
	String  getSeverity() {
		return severity;
	}
	
	String getPriority() {
		return priority;
	}
	
	String  getstatus() {
		return status;
	}
	String assignedDeveloper() {
		return assignedDeveloper;
	}
	
	void getAssignedDeveloper(String bugId2, String assignedDeveloper) {
		
		this.assignedDeveloper=assignedDeveloper;
		updateStatus("in development");	
	}
	
	void updateStatus (String newstatus) {
		status = newstatus;
		System.out.println("status display:"+status);
	}
	
	 void displayBugSummary() {
		 System.out.println("The bug is is:"+getbugId() );
		 System.out.println("The application Name is:"+getApplicationName());
		 System.out.println("The bug title is:"+getBugTitle());
		 System.out.println("the severity of the bug is:"+getSeverity());
		 System.out.println("the priority of the bug is:"+getPriority());
		 System.out.println("the status of the bug is:"+getstatus());
		 System.out.println("the assigned Developer of the bug is:"+assignedDeveloper());	 
	 }

	public static void main(String[] args) {
		BugTracker b = new BugTracker();
		b.bugId = "S107889";
		b.applicationName = "vcube.com";
		b.bugTitle = "Root checking authentication properly on home page";
		b.severity="medium";
		b.priority ="3";
		b.status = "open";
		b.assignedDeveloper ="teena";
		
		b.getAssignedDeveloper(b.bugId,"shalini");
	    b.displayBugSummary();
		
	}

}
