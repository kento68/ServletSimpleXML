package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class HelloWorld extends HttpServlet {//[]1]
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
           throws ServletException, IOException {//[2]
        response.setContentType("text/html");//[3]
        PrintWriter out = response.getWriter();//[4]
        out.println("<html><head></head><body>");//[5]
        out.println("<p>Simple Application</p>");//[6]
        out.println("<p>Hello World!!</p>");//[7]
        out.println("</body></html>");//[8]
    }
}