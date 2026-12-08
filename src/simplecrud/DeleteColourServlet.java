package simplecrud;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class DeleteColourServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        DBUtil.deleteColour(id);
        res.sendRedirect("ListColourServlet");
    }
}
