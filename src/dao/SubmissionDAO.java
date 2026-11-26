package dao;

import model.Submission;
import java.sql.*;
import java.util.*;

public class SubmissionDAO {

    public int save(Submission s) throws SQLException {

        String query = "INSERT INTO submissions(user_id, problem_id, language, source_code, status, details) VALUES(?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, s.getUserId());
            ps.setInt(2, s.getProblemId());
            ps.setString(3, s.getLanguage());
            ps.setString(4, s.getSourceCode());
            ps.setString(5, s.getStatus());
            ps.setString(6, s.getDetails());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return -1;
    }

    public List<Submission> findByUser(int userId) throws SQLException {

        List<Submission> list = new ArrayList<>();

        String query = "SELECT * FROM submissions WHERE user_id=? ORDER BY submitted_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Submission s = new Submission(
                    rs.getInt("submission_id"),
                    userId,
                    rs.getInt("problem_id"),
                    rs.getString("source_code"),
                    rs.getString("language"),
                    rs.getString("status"),
                    rs.getString("details"),
                    rs.getTimestamp("submitted_at").toLocalDateTime()
                );

                list.add(s);
            }
        }

        return list;
    }
}