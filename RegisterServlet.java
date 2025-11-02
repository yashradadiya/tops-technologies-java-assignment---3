import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name="RegisterServlet", urlPatterns="/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name"); String email = req.getParameter("email");
        // For demo, store user in session
        req.getSession().setAttribute("user", name);
        resp.sendRedirect(req.getContextPath() + "/jsp/Success.jsp?name=" + java.net.URLEncoder.encode(name, "UTF-8") + "&email=" + java.net.URLEncoder.encode(email, "UTF-8"));
    }
}
