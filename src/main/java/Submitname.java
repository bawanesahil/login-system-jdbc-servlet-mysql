

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@WebServlet("/Submitname")
public class Submitname extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public Submitname() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub\
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String name = request.getParameter("fullname");
		
		try {
			 Class.forName("com.mysql.cj.jdbc.Driver");
			 Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/logpage","root","xyz_pass");
			 PreparedStatement ps = con.prepareStatement("INSERT INTO unm (name) VALUE(?)");
			 ps.setString(1, name);
			 ps.executeUpdate();
			 
			 // send message to jsp
			 request.setAttribute("sname", name);
			 // forward
			 RequestDispatcher rd = request.getRequestDispatcher("submitname.jsp");
			 rd.forward(request, response);
		} catch(Exception e) {
			out.print(e);
		}
		
		
	}

}
