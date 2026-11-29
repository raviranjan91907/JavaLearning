package Com.Servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {

    @Override
    public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

        res.setContentType("text/html");

        //taking the data form the html form
        String name=req.getParameter("username");
        String city=req.getParameter("city");


        RequestDispatcher requestDispatcher=req.getRequestDispatcher("/SecondServlet");

        //create a session
        HttpSession session=req.getSession();


        //setting the time interval of the session
        /*
        The session timeout is 2000 seconds, because setMaxInactiveInterval() accepts time in seconds.
        Let's convert it:
        - 2000 seconds
        - 33 minutes
        - 20 seconds

        After that we can the access the data set in the session
         */
        session.setMaxInactiveInterval(2000);

        //storing the value name and city into the session
        session.setAttribute("name",name);
        session.setAttribute("city",city);

        requestDispatcher.forward(req,res);


    }
}
