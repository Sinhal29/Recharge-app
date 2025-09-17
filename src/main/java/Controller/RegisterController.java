package Controller;

import java.io.IOException;

import java.util.LinkedList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Dao.RechargeDao;
import Dao.RechargeDaoImpl;
import Model.Register;

/**
 * Servlet implementation class RegisterController
 */
@WebServlet("/RegisterController")
public class RegisterController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String userPNo=request.getParameter("userPNo");
		String userName=request.getParameter("userName");
		String pass=request.getParameter("pass");
		double accBal=Double.parseDouble(request.getParameter("accBal"));
		
		Register robj=new Register(userPNo, userName, pass, accBal);
		
		List<Register> lstregister=new LinkedList<Register>();
		lstregister.add(robj);
		
		 HttpSession session=request.getSession();
	     session.setAttribute("lstregister",lstregister);
	     
	    RechargeDao rdao=new RechargeDaoImpl();
	    int i=rdao.register(lstregister);
	    
	    
        if(i>0) {
    	    response.sendRedirect("LoginView.html");
        }
        else {
    	    response.sendRedirect("Error.html");

        }
        
       
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
