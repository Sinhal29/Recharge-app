package Dao;

import java.util.List;

import Model.Bill;
import Model.Login;
import Model.Register;

public interface RechargeDao {

	int createrecord(List<Bill> billList);
	int register(List<Register> lstregister);
	boolean updaterecord(List<Bill> billList);
	boolean validateuser(List<Login> lstlogin);
	List<Bill> displayAll();
}
