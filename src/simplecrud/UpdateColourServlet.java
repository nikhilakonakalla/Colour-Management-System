package simplecrud;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class UpdateColourServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        String hex = req.getParameter("hex");
        DBUtil.updateColour(new Colour(id, name, hex));
        res.sendRedirect("ListColourServlet");
    }
}
