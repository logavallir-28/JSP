
package controller;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Patientmodel;
import service.PatientServices;

@WebServlet({"/insertpatient", "/updatepatient"})
public class UpdatePatientController extends HttpServlet {

    PatientServices patientService = new PatientServices();

    @Override
    public void doPost(HttpServletRequest request,
            HttpServletResponse response) throws IOException {

        Patientmodel patientmodel = new Patientmodel();

        patientmodel.setPatientname(request.getParameter("patientname"));
        patientmodel.setAge(Integer.parseInt(request.getParameter("age")));
        patientmodel.setPhoneno(request.getParameter("phoneno"));
        patientmodel.setProblem(request.getParameter("problem"));
        patientmodel.setDoctorname(request.getParameter("doctorname"));
        patientmodel.setTiming(request.getParameter("timing"));

        String result;

        if (request.getServletPath().equals("/insertpatient")) {
            result = patientService.insertlogic(patientmodel);
        } else {
            patientmodel.setToken(Integer.parseInt(request.getParameter("token")));
            result = patientService.updatelogic(patientmodel);
        }
        response.setContentType("text/html");
        response.getWriter().println(result);
    }
}
