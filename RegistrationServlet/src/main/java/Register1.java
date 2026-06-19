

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
import java.sql.SQLException;


@WebServlet("/Register1")
public class Register1 extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("control");
		String name=request.getParameter("name");
		String city=request.getParameter("city");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/college";
			String user="root";
			String password="Aryan123#";
			Connection connect = DriverManager.getConnection(url, user, password);
			PreparedStatement pstm = connect.prepareStatement("INSERT INTO info(name,city)" + "VALUES(?,?)");
			pstm.setString(1,name);
			pstm.setString(2,city);
			int rowAffected=pstm.executeUpdate();
			PrintWriter writter = response.getWriter();
			if(rowAffected != 0) {
				writter.println("Insertion successfull! Add more data");
			}else {
				writter.println("Don't get frustrated, Try Again!");
			}
			pstm.close();
			connect.close();
		} catch (ClassNotFoundException e) {
	
			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}

}
