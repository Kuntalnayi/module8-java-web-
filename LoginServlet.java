
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        HttpSession session = request.getSession();

        if (user.equals("admin") && pass.equals("123")) {
            session.setAttribute("username", user);

            Cookie userCookie = new Cookie("username", user);
            userCookie.setMaxAge(30 * 60);
            response.addCookie(userCookie);

            response.sendRedirect("welcome.jsp");
        } else {
            response.sendRedirect("login.jsp");
        }
    }
}
