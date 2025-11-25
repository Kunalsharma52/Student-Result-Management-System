package studentproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ResultDAO {

    public void addResult(Result r) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO results (student_id, marks, grade) VALUES (?, ?, ?)"
            );
            ps.setInt(1, r.getStudentId());
            ps.setInt(2, r.getMarks());
            ps.setString(3, r.getGrade());
            ps.executeUpdate();

            System.out.println("Result saved!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showResults() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM results");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt(1) + " | " +
                                rs.getInt(2) + " | " +
                                rs.getString(3)
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
