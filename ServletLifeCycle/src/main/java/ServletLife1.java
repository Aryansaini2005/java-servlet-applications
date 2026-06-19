

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/ServletLife1")
public class ServletLife1 extends HttpServlet {
	private static final long serialVersionUID = 1L;
	static {
		System.out.println("class is loaded");
	}
	ServletLife1() {
		System.out.println("object is created");
	}
	
	public void init(ServletConfig config) throws ServletException {
		System.out.println("servlet initialized");
	}

	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("handle servise like requedt and response");
	}
	public void destroy() {
		
	}

}
