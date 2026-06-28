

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

@WebServlet("/forgot")
public class Forgot extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public Forgot() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/logpage","root","xyz_pass");
			String email = request.getParameter("email");
			String password = request.getParameter("newpass");
			
			PreparedStatement ps = con.prepareStatement("UPDATE log1 SET password=? WHERE email=?");
			ps.setString(2, email);
			ps.setString(1, password);
			
			int i = ps.executeUpdate();
			if(i>0) {
				response.sendRedirect("update.html");
			} else {
				response.sendRedirect("incorrect.html");
			}
			
		} catch (Exception e)
		{
			e.printStackTrace();
			out.println(e);
			}
		}

	

}
