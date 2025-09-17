package Controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Dao.RechargeDao;
import Dao.RechargeDaoImpl;
import Model.Bill;
import Model.Recharge;
import Model.Register;

/**
 * Servlet implementation class BillController
 */
@WebServlet("/BillController")
public class BillController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BillController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		doPost(request,response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		HttpSession session=request.getSession();

		String userPNo=null;
		String recPNo=null;
		String mobOp=null;
		double reAmt=0;
		double accBal=0;
		Date date=new Date();
		
		List<Recharge> rechargeList=(List<Recharge>)session.getAttribute("RechargeList");
		if(rechargeList != null) {
			for(Recharge recharge:rechargeList) {
				reAmt=recharge.getRechargeAmt();
				recPNo=recharge.getRecPNo();
				mobOp=recharge.getMobOp1();
			}
			
		}
		
		List<Register> lstregister=(List<Register>)session.getAttribute("lstregister");
		if(lstregister != null && !lstregister.isEmpty()) {
			Register r=lstregister.get(0);
			 userPNo=r.getUserPNo();
			 accBal=r.getAccBal();
		}
		
		
		Bill bobj=new Bill(userPNo, recPNo, mobOp, reAmt, accBal, date);
		
		List<Bill> billList=new ArrayList<Bill>();
        billList.add(bobj);
		
		session.setAttribute("BillList", billList);
			
		RechargeDao rdao=new RechargeDaoImpl();
  		int i=rdao.createrecord(billList);
	    
  		if(i>0) {
  			response.sendRedirect("PrintBill.jsp");
  		}
  		else {
  			response.sendRedirect("Error.jsp");

  		}
  		
  		RechargeDaoImpl redao=new RechargeDaoImpl();
  		boolean b=redao.updaterecord(billList);
	}

}
