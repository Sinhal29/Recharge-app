package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import Model.Bill;
import Model.Login;
import Model.Register;

public class RechargeDaoImpl implements RechargeDao {

	@Override
	public int createrecord(List<Bill> billList) {
        int i=0;
        Connection con=JDBConnection.myConnection();
        Bill b=billList.get(0);
        try {
			PreparedStatement pstate=con.prepareStatement("insert into bill values(?,?,?,?,?)");
			pstate.setString(1,b.getUserPNo());
			pstate.setString(2,b.getRecPNo());
			pstate.setString(3,b.getMobOp());
			pstate.setDouble(4,b.getAccBal());
			pstate.setDouble(5,b.getReAmt());
			i=pstate.executeUpdate();
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return i;
	}

	@Override
	public int register(List<Register> lstregister) {
		int i=0;
		Connection con=JDBConnection.myConnection();
		Register rmodel=lstregister.get(0);
		try {
			PreparedStatement pstate=con.prepareStatement("insert into register values (?,?)");
			pstate.setString(1,rmodel.getUserName());
			pstate.setString(2,rmodel.getPass());
			i=pstate.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    try {
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return i;
	}

	@Override
	public boolean updaterecord(List<Bill> billList) {

		boolean b1=false;
		Connection con=JDBConnection.myConnection();
		Bill b=billList.get(0);
		try {
			PreparedStatement pstate=con.prepareStatement("UPDATE bill SET accBal=accBal-? WHERE userPNo=?");
			pstate.setDouble(1,b.getReAmt());
			pstate.setString(2,b.getUserPNo());
			ResultSet result=pstate.executeQuery();
			if(result.next()) {
				b1=true;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return b1;
	}

	@Override
	public boolean validateuser(List<Login> lstlogin) {
		boolean b=false;
		Connection con=JDBConnection.myConnection();
		
		Login lobj=lstlogin.get(0);
		
		try {
			PreparedStatement pstate=con.prepareStatement("select * from register where userName=? and pass=?");
			pstate.setString(1,lobj.getuserName());
			pstate.setString(2,lobj.getPass());
			ResultSet result=pstate.executeQuery();
			if(result.next())
			{
				b=true;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return b;
	}
	

	@Override
	public List<Bill> displayAll() {
		// TODO Auto-generated method stub
		return null;
	}

}
