package Model;

import java.util.Date;

public class Bill {

	private String userPNo;
	private String recPNo;
	private String mobOp;
	private double reAmt;
	private double accBal;
	private Date date;
	public Bill(String userPNo, String recPNo, String mobOp, double reAmt, double accBal, Date date) {
		super();
		this.userPNo = userPNo;
		this.recPNo = recPNo;
		this.mobOp = mobOp;
		this.reAmt = reAmt;
		this.accBal = accBal;
		this.date = date;
	}
	public String getUserPNo() {
		return userPNo;
	}
	public void setUserPNo(String userPNo) {
		this.userPNo = userPNo;
	}
	public String getRecPNo() {
		return recPNo;
	}
	public void setRecPNo(String recPNo) {
		this.recPNo = recPNo;
	}
	public String getMobOp() {
		return mobOp;
	}
	public void setMobOp(String mobOp) {
		this.mobOp = mobOp;
	}
	public double getReAmt() {
		return reAmt;
	}
	public void setReAmt(double reAmt) {
		this.reAmt = reAmt;
	}
	public double getAccBal() {
		return accBal;
	}
	public void setAccBal(double accBal) {
		this.accBal = accBal;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
    
}
