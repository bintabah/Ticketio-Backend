package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet(name = "mytest",
urlPatterns = {"/myurl"})
/**
 * MyServlet class
 */ 
public class MyServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    /**
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException
     * Define the doGet method
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        PrintWriter p = new PrintWriter(response.getOutputStream());
        p.println("Hello, World!");
        p.flush();
    }

    @Override
    /**
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException
     * Define the doPost method
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        super.doPost(request, response);
    }
    
}
