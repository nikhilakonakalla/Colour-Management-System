package simplecrud;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ListColourServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        List<Colour> list = DBUtil.getAllColours();
        req.setAttribute("colours", list);
        RequestDispatcher rd = req.getRequestDispatcher("list.jsp");
        rd.forward(req, res);
    }
}
