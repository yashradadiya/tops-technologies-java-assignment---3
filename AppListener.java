import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class AppListener implements ServletContextListener {
    @Override public void contextInitialized(ServletContextEvent sce) {
        System.out.println("WebApp starting - AppListener contextInitialized"); 
        sce.getServletContext().setAttribute("appName", "Module8WebApp");
    }
    @Override public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("WebApp stopping - AppListener contextDestroyed"); 
    }
}
