package org.example.freelance.DAO;

import org.example.freelance.Database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    // Check if email already exists
    public static boolean emailExists(String email) {
        String sql = "SELECT 1 FROM users WHERE email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
            return true; // assume exists on error
        }
    }

    // Insert new student
    public static boolean insertStudent(String full_name, String email, String password) {
        String insertUserSQL = "INSERT INTO users(full_name, email, password, role) VALUES (?, ?, ?, 'STUDENT')";
        String insertStudentSQL = "INSERT INTO students(student_id, completion_rate, rating) VALUES (?, 0, 0)";

        try (Connection conn = DBConnection.getConnection()) {

            conn.setAutoCommit(false); // start transaction

            // insert into users
            PreparedStatement userStmt = conn.prepareStatement(insertUserSQL, PreparedStatement.RETURN_GENERATED_KEYS);
            userStmt.setString(1, full_name);
            userStmt.setString(2, email);
            userStmt.setString(3, password);
            userStmt.executeUpdate();

            ResultSet keys = userStmt.getGeneratedKeys();
            if (keys.next()) {
                int student_id = keys.getInt(1);

                // insert into students
                PreparedStatement studentStmt = conn.prepareStatement(insertStudentSQL);
                studentStmt.setInt(1, student_id);
                studentStmt.executeUpdate();

                conn.commit(); // commit transaction
                return true;
            } else {
                conn.rollback();
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static int getActiveGigStudent() {
        String getActiveStudentsql =
                "SELECT COUNT(*) AS active_count " +
                        "FROM students s " +
                        "JOIN gig_applications ga ON s.student_id = ga.student_id " +
                        "WHERE ga.action = 'ACCEPT'";

        int count = 0;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(getActiveStudentsql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                count = rs.getInt("active_count");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }

    public static int getWatchedGigStudent() {
        String getWatchedStudentsql =
                "SELECT COUNT(*) AS watch_count " +
                        "FROM students s " +
                        "JOIN gig_applications ga ON s.student_id = ga.student_id " +
                        "WHERE ga.action = 'WATCH'";

        int count = 0;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(getWatchedStudentsql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                count = rs.getInt("watch_count");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
    public static int getCompletedGigStudent(int studentId) {

        String sql =
                "SELECT COUNT(DISTINCT ga.gig_id) AS completed_count " +
                        "FROM gig_applications ga " +
                        "JOIN gigs g ON ga.gig_id = g.gig_id " +
                        "WHERE ga.action = 'ACCEPT' " +
                        "AND g.state = 'COMPLETED' " +
                        "AND ga.student_id = ?";

        int count = 0;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                count = rs.getInt("completed_count");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }


}

