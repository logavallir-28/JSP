
package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.Patientmodel;

public class PatientServices {

    // INSERT QUERY
    String insertdetails = "insert into patienttable(patientname,age,phoneno,problem,doctorname,timing)"
            + " values(?,?,?,?,?,?)";

    public String insertlogic(Patientmodel patientmodel) {

        dbconnection db = new dbconnection();

        try {
            Connection con = db.Dbconnection();

            if (con == null) {
                return "Database connection failed";
            }

            PreparedStatement ps = con.prepareStatement(insertdetails);

            ps.setString(1, patientmodel.getPatientname());
            ps.setInt(2, patientmodel.getAge());
            ps.setString(3, patientmodel.getPhoneno());
            ps.setString(4, patientmodel.getProblem());
            ps.setString(5, patientmodel.getDoctorname());
            ps.setString(6, patientmodel.getTiming());

            int result = ps.executeUpdate();

            if (result == 1 ) {
                return "Patient inserted successfully";
            } else {
                return "Insert failed";
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return "Insert failed";
    }


    // UPDATE QUERY
    String updatedetails = "update patienttable set patientname=?,age=?,phoneno=?,problem=?,doctorname=?,"
            + "timing=? where token=?";

    public String updatelogic(Patientmodel patientmodel) {

        dbconnection db = new dbconnection();

        try {
            Connection con = db.Dbconnection();

            if (con == null) {
                return "Database connection failed";
            }

            PreparedStatement ps = con.prepareStatement(updatedetails);

            ps.setString(1, patientmodel.getPatientname());
            ps.setInt(2, patientmodel.getAge());
            ps.setString(3, patientmodel.getPhoneno());
            ps.setString(4, patientmodel.getProblem());
            ps.setString(5, patientmodel.getDoctorname());
            ps.setString(6, patientmodel.getTiming());
            ps.setInt(7, patientmodel.getToken());

            int result = ps.executeUpdate();

            if (result == 1 ) {
                return "Patient updated successfully";
            } else {
                return "Patient not found";
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return "Update failed";
    }
}
