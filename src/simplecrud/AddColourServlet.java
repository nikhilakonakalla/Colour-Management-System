package simplecrud;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class AddColourServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String name = req.getParameter("name");
        String hex = req.getParameter("hex");
        DBUtil.addColour(new Colour(name, hex));
        res.sendRedirect("ListColourServlet");
    }
}
