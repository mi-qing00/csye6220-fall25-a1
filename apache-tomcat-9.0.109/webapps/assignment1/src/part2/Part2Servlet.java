package part2;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

public class Part2Servlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        try {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Assignment 1 - Part 2 </title>");
            out.println("</head>");


            out.println("<body>");
            out.println("<h1>Assignment 1 - Part 2: Display Request Headers</h1>");
            out.println("<a href='/assignment1/'>Return to Home</a>");
            out.println("<h2>Request Headers</h2>");
            out.println("<table border='1'>");
            out.println("<tr>");
            out.println("<th>Header Name</th>");
            out.println("<th>Header Value</th>");
            out.println("</tr>");
            Enumeration<String> headerNames = request.getHeaderNames();
            while (headerNames.hasMoreElements()) {
                String headerName = headerNames.nextElement();
                String headerValue = request.getHeader(headerName);
                out.println("<tr>");
                out.println("<td>" + headerName + "</td>");
                out.println("<td>" + headerValue + "</td>");
                out.println("</tr>");
            }
            out.println("</table>");
            out.println("</body>");
            out.println("</html>");
        } finally {
            out.close();
        }
    }
}
