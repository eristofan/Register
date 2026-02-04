
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ContactServlet")
public class ContactServlet extends HttpServlet {

private static final long serialVersionUID = 1L;

private static ArrayList<Contact> contactList = new ArrayList<>();

@Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    String firstName = request.getParameter("fName");
    String lastName = request.getParameter("lName");
    String username = request.getParameter("username");
    String password = request.getParameter("password");
    String address = request.getParameter("address");
    String contactNumber = request.getParameter("contactNumber");

    Contact contact = new Contact(
            firstName, lastName, username, password, address, contactNumber
    );

    contactList.add(contact);

    response.setContentType("text/html");
    PrintWriter out = response.getWriter();

    out.println("<!DOCTYPE html>");
    out.println("<html>");
    out.println("<head>");
    out.println("<title>Users List</title>");
    out.println("<link rel='stylesheet' href='style.css'>");
    out.println("</head>");
    out.println("<body>");

    out.println("<div class='card'>");
    out.println("<h2>Registered Users</h2>");
    out.println("<ul>");

    for (Contact c : contactList) {
        out.println("<li>"
                + c.getFirstName() + " " + c.getLastName()
                + " (" + c.getUsername() + ")"
                + "</li>");
    }

    out.println("</ul>");

    out.println("<form action='UserRegistration.html'>");
    out.println("<button type='submit'>Add New User</button>");
    out.println("</form>");

    out.println("</div>");
    out.println("</body>");
    out.println("</html>");
}
}
