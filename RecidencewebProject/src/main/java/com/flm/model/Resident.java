package com.flm.model;

public class Resident {
	
	private int complaintId;

	private String residentname;
	private int bulidingnumber;//bulidingnumber
	private int aptnumber;
	private String user_email;
	private String complaint;
	private String complaintstatus;
	public Resident() {
		
	}
	
public Resident(String complaintstatus) {
	this.complaintstatus=complaintstatus;
		
	}
	
	public Resident(String residentname, int bulidingnumber, int aptnumber, String user_email,
			String complaint, String complaintstatus) {
		super();
		
		this.residentname = residentname;
		this.bulidingnumber = bulidingnumber;
		this.aptnumber = aptnumber;
		this.user_email = user_email;
		this.complaint = complaint;
		this.complaintstatus = complaintstatus;
	}
	
	public int getComplaintId() { 
		return complaintId; 
		}
	public void setComplaintId(int complaintId) { 
		this.complaintId = complaintId; 
		}


	public String getResidentname() {
		return residentname;
	}
	public void setResidentname(String residentname) {
		this.residentname = residentname;
	}
	public int getBulidingnumber() {
		return bulidingnumber;
	}
	public void setBulidingnumber(int bulidingnumber) {
		this.bulidingnumber = bulidingnumber;
	}
	public int getAptnumber() {
		return aptnumber;
	}
	public void setAptnumber(int aptnumber) {
		this.aptnumber = aptnumber;
	}
	
	
	public String getUser_email() {
		return user_email;
	}



	public void setUser_email(String user_email) {
		this.user_email = user_email;
	}


	public String getComplaint() {
		return complaint;
	}
	public void setComplaint(String complaint) {
		this.complaint = complaint;
	}
	public String getComplaintStatus() {
		return complaintstatus;
	}
	public void setComplaintStatus(String complaintstatus) {
		this.complaintstatus = complaintstatus;
	}
	
	@Override
	public String toString() {
		return "Resident [ residentname=" + residentname + ", bluidingnumber="
				+ bulidingnumber + ", aptnumber=" + aptnumber + ", user_email=" + user_email + ", complaint="
				+ complaint + ", complaintstatus=" + complaintstatus + "]";
	}
	
}
