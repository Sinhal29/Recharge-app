package Model;

public class Recharge {
	
	private String recPNo;
	private String mobOp1;
	private double rechargeAmt;
	public Recharge(String recPNo, String mobOp1, double rechargeAmt) {
		super();
		this.recPNo = recPNo;
		this.mobOp1 = mobOp1;
		this.rechargeAmt = rechargeAmt;
	}
	public String getRecPNo() {
		return recPNo;
	}
	public void setRecPNo(String recPNo) {
		this.recPNo = recPNo;
	}
	public String getMobOp1() {
		return mobOp1;
	}
	public void setMobOp1(String mobOp1) {
		this.mobOp1 = mobOp1;
	}
	public double getRechargeAmt() {
		return rechargeAmt;
	}
	public void setRechargeAmt(double rechargeAmt) {
		this.rechargeAmt = rechargeAmt;
	}
	

}
