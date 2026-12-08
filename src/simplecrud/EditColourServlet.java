package simplecrud;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class EditColourServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Colour colour = DBUtil.getColourById(id);
        req.setAttribute("colour", colour);
        RequestDispatcher rd = req.getRequestDispatcher("form.jsp");
        rd.forward(req, res);
    }
}
