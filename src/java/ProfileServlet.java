/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

/**
 * 
 * @author Asus 
 */

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        
        try {

            // Retrieve form data sent from index.html
            String name = request.getParameter("name");
            String studentId = request.getParameter("studentId");
            String program = request.getParameter("program");
            String email = request.getParameter("email");
            String hobbies = request.getParameter("hobbies");
            String introduction = request.getParameter("introduction");
            
            //  server-side validation
            boolean missingField =
                    isEmpty(name) || isEmpty(studentId) || isEmpty(program) ||
                    isEmpty(email) || isEmpty(hobbies) || isEmpty(introduction);
            
            if (missingField) {
                // Redirect back to form with error message
                response.sendRedirect("index.html?error=empty_fields");
                return;
            }

            //-----------------------------------------------------
            String introMessage = introduction.length() > 50 ?
                    "Long intro detected" : "Short intro detected";
            //-----------------------------------------------------
   
            request.setAttribute("name", name.trim());
            request.setAttribute("studentId", studentId.trim());
            request.setAttribute("program", program.trim());
            request.setAttribute("email", email.trim());
            request.setAttribute("hobbies", hobbies.trim());
            request.setAttribute("introduction", introduction.trim());
            request.setAttribute("introMessage", introMessage); // NEW example

            // Forward to JSP
            RequestDispatcher dispatcher = request.getRequestDispatcher("display.jsp");
            dispatcher.forward(request, response);

        } catch (Exception e) {

            // Simple error handling
            PrintWriter out = response.getWriter();
            out.println("<html><body>");
            out.println("<h2>Error Processing Request</h2>");
            out.println("<p>An error occurred: " + e.getMessage() + "</p>");
            out.println("<a href='index.html'>Go Back</a>");
            out.println("</body></html>");

        }
    }
    
    private boolean isEmpty(String s) {
        return (s == null || s.trim().isEmpty());
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("index.html");
    }
}
