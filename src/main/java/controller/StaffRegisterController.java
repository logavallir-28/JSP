
package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Staffmodel;
import service.StaffService;

@WebServlet("/register")
public class StaffRegisterController extends HttpServlet {

    Staffmodel staffmodel = new Staffmodel();

    @Override
    public void doPost(HttpServletRequest request,
                       HttpServletResponse response) throws IOException {

        String id = request.getParameter("staffid");
        String name = request.getParameter("staffname");
        String role = request.getParameter("staffrole");
        String password = request.getParameter("staffpassword");
        String email = request.getParameter("staffemail");

        staffmodel.setStaffid(Integer.parseInt(id));
        staffmodel.setStaffname(name);
        staffmodel.setStaffrole(role);
        staffmodel.setStaffpassword(password);
        staffmodel.setStaffemail(email);

        StaffService staffService = new StaffService();

        int result = staffService.registerStaff(staffmodel);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        if (result > 0) {

            out.println("<h1>Staff Registration Successful</h1>");
            out.println("<a href='login.jsp'>Go to Login</a>");

        } else {

            out.println("<h1>Registration Failed</h1>");
            out.println("<p>Staff ID may already exist or database connection failed.</p>");
            out.println("<a href='register.jsp'>Try Again</a>");

        }
    }
}
