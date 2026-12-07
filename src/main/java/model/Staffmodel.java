package model;

public class Staffmodel {

	private int staffid;
	private String staffname;
	private String staffrole;
	private String staffpassword;
	private String staffemail;
	
	public int getStaffid() {
		return staffid;
	}
	
	public void setStaffid(int staffid) {
		this.staffid=staffid;
	}

	public String getStaffname() {
		return staffname;
	}

	public void setStaffname(String staffname) {
		this.staffname = staffname;
	}

	public String getStaffrole() {
		return staffrole;
	}

	public void setStaffrole(String staffrole) {
		this.staffrole = staffrole;
	}

	public String getStaffpassword() {
		return staffpassword;
	}

	public void setStaffpassword(String staffpassword) {
		this.staffpassword = staffpassword;
	}

	public String getStaffemail() {
		return staffemail;
	}

	public void setStaffemail(String staffemail) {
		this.staffemail = staffemail;
	}
}
