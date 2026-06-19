import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void service(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("in it");
        String name = request.getParameter("name");
        String city = request.getParameter("city");
        RequestDispatcher reqDispatch =
                request.getRequestDispatcher("/SecondServlet");
        HttpSession session = request.getSession();
        session.setAttribute("name", name);

        reqDispatch.forward(request, response);
        //reqDispatch.include(request, response);
        PrintWriter writer = response.getWriter();
		writer.println("<h1> response from first servlet</h1>");
		writer.close(); 
    }
}