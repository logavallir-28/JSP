
package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import service.StaffService;

@WebServlet("/login")
public class StaffLoginController extends HttpServlet {

    @Override
    public void doPost(HttpServletRequest request,
                       HttpServletResponse response) throws IOException {

        String id = request.getParameter("staffid");
        String password = request.getParameter("staffpassword");

        int staffid = Integer.parseInt(id);

        StaffService staffService = new StaffService();

        boolean result = staffService.loginStaff(staffid, password);

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        if (result) {

            out.println("<h1>Login Successful</h1>");
            out.println("<h3>Welcome Staff!</h3>");

        } else {

            out.println("<h1>Invalid Username or Password</h1>");
            out.println("<a href='login.jsp'>Try Again</a>");

        }
    }
}
