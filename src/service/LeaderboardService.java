
package service;

import dao.DBConnection;
import model.LeaderboardEntry;
import java.sql.*;
import java.util.*;

public class LeaderboardService {

    public List<LeaderboardEntry> top(int limit) throws SQLException {

        List<LeaderboardEntry> list = new ArrayList<>();

        String query = "SELECT u.user_id, u.username, u.xp, " +
                       "COUNT(up.problem_id) AS solved " +
                       "FROM users u " +
                       "LEFT JOIN user_progress up " +
                       "ON u.user_id = up.user_id " +
                       "GROUP BY u.user_id, u.username, u.xp " +
                       "ORDER BY u.xp DESC " +
                       "LIMIT ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, limit);

            try (ResultSet rs = ps.executeQuery()) {

                int rank = 1;

                while (rs.next()) {

                    int id = rs.getInt("user_id");
                    String name = rs.getString("username");
                    int xp = rs.getInt("xp");
                    int solved = rs.getInt("solved");

                    LeaderboardEntry entry =
                            new LeaderboardEntry(rank, id, name, xp, solved);

                    list.add(entry);

                    rank++;
                }
            }
        }

        return list;
    }
}
