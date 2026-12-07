
package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Staffmodel;

public class StaffService {

    dbconnection db = new dbconnection();

    // STAFF REGISTRATION

    public int registerStaff(Staffmodel staffmodel) {

        String insert = "INSERT INTO stafftable(staffid,staffname,staffrole,staffpassword,staffemail) VALUES(?,?,?,?,?)";

        try (Connection con = db.Dbconnection()) {

            if (con == null) {
                return 0;
            }

            try (PreparedStatement ps = con.prepareStatement(insert)) {

                ps.setInt(1, staffmodel.getStaffid());
                ps.setString(2, staffmodel.getStaffname());
                ps.setString(3, staffmodel.getStaffrole());
                ps.setString(4, staffmodel.getStaffpassword());
                ps.setString(5, staffmodel.getStaffemail());

                int result = ps.executeUpdate();

                return result;
            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return 0;
    }

    // STAFF LOGIN

    public boolean loginStaff(int id, String password) {

        String select = "SELECT * FROM stafftable WHERE staffid=? AND staffpassword=?";

        try (Connection con = db.Dbconnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(select)) {

                ps.setInt(1, id);
                ps.setString(2, password);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        return true;
                    }
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;
    }
}
