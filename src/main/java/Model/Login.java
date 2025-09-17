package Model;

public class Login {

	private String userName;
	private String pass;
	public Login(String userName, String pass) {
		super();
		this.userName = userName;
		this.pass = pass;
	}
	public String getuserName() {
		return userName;
	}
	public void setuserName(String userName) {
		this.userName = userName;
	}
	public String getPass() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	
}
