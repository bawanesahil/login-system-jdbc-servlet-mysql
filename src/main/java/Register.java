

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


@WebServlet("/register")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public Register() {
        super();
        // TODO Auto-generated constructor stub
    }
    @Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/logpage","root","xyz_pass");
			String username = request.getParameter("uname");
			String password = request.getParameter("pass");
			String address = request.getParameter("add");
			String email = request.getParameter("email");
			
			PreparedStatement ps = con.prepareStatement("INSERT INTO log1 VALUES (?,?,?,?)");
			ps.setString(1, username);
			ps.setString(3, email);
			ps.setString(4, address);
			ps.setString(2, password);
			
			int i = ps.executeUpdate();
			
			if(i>0) {
				response.sendRedirect("success.html");
			} else {
				response.sendRedirect("incorrect.html");
			}
			
		} catch(Exception e) {
			e.printStackTrace();
			out.println(e);
		}
		
		
	}

}
