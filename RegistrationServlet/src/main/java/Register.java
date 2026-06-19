import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Register")
public class Register extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String city = request.getParameter("city");

        response.setContentType("text/html");
        response.sendRedirect(request.getContextPath() + "/success.jsp");

//        PrintWriter writer = response.getWriter();
//
//        writer.println("<h2>Hello " + name + "</h2>");
//        writer.println("<p>It's great to hear that you are from " + city + "</p>");
    }
}