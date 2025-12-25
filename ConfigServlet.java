public import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;

import javax.servlet.http.HttpServletResponse;

public class ConfigServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ServletConfig config = getServletConfig();
        String adminEmail = config.getInitParameter("adminEmail");
        String appName = config.getInitParameter("appName");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h2>ServletConfig Initialization Parameters</h2>");
        out.println("Application Name: " + appName + "<br>");
        out.println("Admin Email: " + adminEmail);
    }
}
{
    
}
