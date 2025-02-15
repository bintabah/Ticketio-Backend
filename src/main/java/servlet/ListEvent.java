package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import dao.EventDao;
import domain.Event;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet(name = "events",
urlPatterns = {"/events"})
/**
 * MyServlet class
 */ 
public class ListEvent extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EventDao eventDao;

    @Override
    public void init() throws ServletException {
        super.init();
        eventDao = new EventDao();
    }
    
    @Override
    /**
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException
     * Define the doGet method
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");
        
        List<Event> events = eventDao.getAllEvents();
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"en\">");
        out.println("<head>");
        out.println("<meta charset=\"UTF-8\">");
        out.println("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
        out.println("<title>List of upcoming events</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>List of upcoming events</h1>");
        out.println("<table border=\"1\">");
        out.println("<tr>");
        out.println("<th>#</th>");
        out.println("<th>Label</th>");
        out.println("<th>Date</th>");
        out.println("<th>Location</th>");
        out.println("<th>Price</th>");
        out.println("<th>Capacity</th>");
        out.println("<th>Popularity</th>");
        out.println("<th>NbTickets</th>");
        out.println("<th>Artist</th>");
        out.println("</tr>");
        
        for (Event event : events) {
            out.println("<tr>");
            out.println("<td>" + event.getEventId() + "</td>");
            out.println("<td>" + event.getLabel() + "</td>");
            out.println("<td>" + event.getDate() + "</td>");
            out.println("<td>" + event.getPlace() + "</td>");
            out.println("<td>" + event.getPrice() + "</td>");
            out.println("<td>" + event.getCapacity() + "</td>");
            out.println("<td>" + event.getPopularity() + "</td>");
            out.println("<td>" + event.getTickets().size() + "</td>");
            out.println("<td>" + event.getArtist().getName() + "</td>");
            out.println("</tr>");
        }
        
        out.println("</table>");
        out.println("</body>");
        out.println("</html>");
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
