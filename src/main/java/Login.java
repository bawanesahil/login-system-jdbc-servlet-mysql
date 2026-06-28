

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
import java.sql.ResultSet;

@WebServlet("/login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/logpage","root","xyz_pass");
			String username = request.getParameter("uname");
			String password = request.getParameter("pass");
			PreparedStatement ps = con.prepareStatement("SELECT * FROM log1 WHERE username=? AND password=?");
			
			ps.setString(1, username);
			ps.setString(2, password);
			
			
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				response.sendRedirect("welcome.html");
			} else {
				response.sendRedirect("error.html");
			}
			
			rs.close();
			ps.close();
			con.close();
			out.close();
	} catch (Exception e) {
		e.printStackTrace();
		out.println(e);
		}
	}

}
