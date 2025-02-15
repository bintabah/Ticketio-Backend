package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import dao.EventDao;
import domain.Artist;
import domain.Event;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jpa.EntityManagerHelper;

@WebServlet(name = "events",
urlPatterns = {"/events"})
/**
 * MyServlet class
 */ 
public class EventServlet extends HttpServlet {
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
        String label = request.getParameter("label");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date date = null;
        try {
            date = sdf.parse(request.getParameter("date"));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        String place = request.getParameter("place");
        Double price = Double.parseDouble(request.getParameter("price"));
        String description = request.getParameter("description");
        int capacity = Integer.parseInt(request.getParameter("capacity"));
        String status = request.getParameter("status");
        int popularity = Integer.parseInt(request.getParameter("popularity"));

        Event event = new Event(label, date, place, price, description, capacity, status, popularity);
        event.setArtist(new Artist());
        eventDao.createEvent(event);
        response.sendRedirect("events");
    }
}
