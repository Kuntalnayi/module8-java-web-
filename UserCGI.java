
import java.io.*;

public class UserCGI {

    public static void main(String[] args) throws Exception {

        // Read input from browser
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        String input = br.readLine();

        String name = "";
        String email = "";

        // Parse input
        if (input != null) {
            String[] data = input.split("&");
            for (String s : data) {
                if (s.startsWith("username")) {
                    name = s.split("=")[1];
                } else if (s.startsWith("email")) {
                    email = s.split("=")[1];
                }
            }
        }

        // Send response
        System.out.println("Content-Type: text/html\n");
        System.out.println("<html><body>");
        System.out.println("<h2>User Details</h2>");
        System.out.println("Name: " + name + "<br>");
        System.out.println("Email: " + email);
        System.out.println("</body></html>");
    }
}
