package Controller;

import java.io.IOException;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Dao.RechargeDaoImpl;
import Model.Recharge;
import Model.Register;

/**
 * Servlet implementation class RechargeController
 */
@WebServlet("/RechargeController")
public class RechargeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RechargeController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		HttpSession session=request.getSession();

		
		String recPNo=request.getParameter("recPNo");
	    String mobOp1=request.getParameter("mobOp");
	    double rechargeAmt=Double.parseDouble(request.getParameter("rechargeAmt"));
		
	 
		Recharge recharge = new Recharge(recPNo,mobOp1,rechargeAmt);
		
		List<Recharge> rechargeList=new ArrayList<Recharge>();
		rechargeList.add(recharge);
		
		session.setAttribute("RechargeList", rechargeList);
		response.sendRedirect("ConfirmDetails.jsp");
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response, Object mobOp) throws ServletException, IOException {
		// TODO Auto-generated method stub
	    doGet(request, response);
	}

}
