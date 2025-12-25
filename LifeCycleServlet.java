
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LifeCycleServlet extends HttpServlet {

    // 1. init() method
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        System.out.println("init() method called - Servlet Initialized");
    }

    // 2. service() method
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("service() method called - Request Processing");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Servlet Life Cycle Demo</h2>");
        out.println("<p>Check server console for life cycle logs.</p>");
        out.println("</body></html>");
    }

    // 3. destroy() method
    public void destroy() {
        System.out.println("destroy() method called - Servlet Destroyed");
    }
}
