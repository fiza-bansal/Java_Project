package dao;

import model.UserProgress;
import java.sql.*;

public class ProgressDAO {

    public UserProgress getProgress(int userId) throws SQLException {

        String q = "SELECT COUNT(DISTINCT problem_id) solved, " +
                   "(SELECT COUNT(*) FROM submissions WHERE user_id=?) submissions, " +
                   "u.xp FROM users u " +
                   "LEFT JOIN user_progress p ON p.user_id=u.user_id " +
                   "WHERE u.user_id=? GROUP BY u.user_id,u.xp";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(q)) {

            ps.setInt(1, userId);
            ps.setInt(2, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new UserProgress(
                    userId,
                    rs.getInt("solved"),
                    rs.getInt("submissions"),
                    rs.getInt("xp")
                );
            }
        }

        return new UserProgress(userId, 0, 0, 0);
    }
}