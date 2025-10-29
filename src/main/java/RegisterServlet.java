import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.*;
import javax.servlet.http.*;

public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
           // Connection conn = DriverManager.getConnection(jdbcURL, dbUser, dbPassword);
			Connection conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","system","552005");

            PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO users (username, password) VALUES (?, ?)");
            stmt.setString(1, username);
            stmt.setString(2, password);

            int i = stmt.executeUpdate();

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            if (i > 0) {
                out.println("<h3>Registration successful. <a href='login.html'>Login Here</a></h3>");
            } else {
                out.println("<h3>Registration failed. Try again.</h3>");
            }

            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
