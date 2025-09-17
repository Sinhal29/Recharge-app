package Model;

public class Register {

	private String userPNo;
	private String userName;
	private String pass;
	private double accBal;
	public Register(String userPNo, String userName, String pass, double accBal) {
		super();
		this.userPNo = userPNo;
		this.userName = userName;
		this.pass = pass;
		this.accBal = accBal;
	}
	public String getUserPNo() {
		return userPNo;
	}
	public void setUserPNo(String userPNo) {
		this.userPNo = userPNo;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPass() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	public double getAccBal() {
		return accBal;
	}
	public void setAccBal(double accBal) {
		this.accBal = accBal;
	}
	
}
