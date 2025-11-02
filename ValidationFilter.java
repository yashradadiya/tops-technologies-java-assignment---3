import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebFilter(urlPatterns = {"/register"})
public class ValidationFilter implements Filter {
    public void init(FilterConfig filterConfig) {}
    public void destroy() {}
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        String name = req.getParameter("name"); String email = req.getParameter("email");
        if (name == null || name.trim().isEmpty() || email == null || email.trim().isEmpty()) {
            res.getWriter().println("Validation failed: name and email required.");
            return;
        }
        chain.doFilter(request, response);
    }
}
