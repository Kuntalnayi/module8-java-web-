
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class UserServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get user input
        String name = request.getParameter("username");
        String email = request.getParameter("email");

        // Set response type
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Display response
        out.println("<html><body>");
        out.println("<h2>User Details</h2>");
        out.println("Name: " + name + "<br>");
        out.println("Email: " + email);
        out.println("</body></html>");
    }
}
