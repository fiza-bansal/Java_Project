
package dao;

import model.UserProgress;
import java.sql.*;

public class ProgressDAO {

    // Records a solved problem and awards XP only once.
    public boolean recordSolved(int userId, int problemId, int xp)
            throws SQLException {

        try (Connection c = DBConnection.getConnection()) {

            c.setAutoCommit(false);

            try {

                String insert = "INSERT IGNORE INTO user_progress " +
                        "(user_id, problem_id, xp_awarded) VALUES (?, ?, ?)";

                int inserted;

                try (PreparedStatement ps = c.prepareStatement(insert)) {

                    ps.setInt(1, userId);
                    ps.setInt(2, problemId);
                    ps.setInt(3, xp);

                    inserted = ps.executeUpdate();
                }

                // Increase XP only if a new solved record was inserted.
                if (inserted > 0) {

                    String update = "UPDATE users SET xp = xp + ? WHERE user_id = ?";

                    try (PreparedStatement ps = c.prepareStatement(update)) {

                        ps.setInt(1, xp);
                        ps.setInt(2, userId);

                        ps.executeUpdate();
                    }
                }

                c.commit();

                return inserted > 0;

            } catch (SQLException e) {

                c.rollback();
                throw e;
            }
        }
    }

    // Retrieves the user's progress.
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

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new UserProgress(
                        userId,
                        rs.getInt("solved"),
                        rs.getInt("submissions"),
                        rs.getInt("xp")
                    );
                }
            }
        }

        return new UserProgress(userId, 0, 0, 0);
    }
}
