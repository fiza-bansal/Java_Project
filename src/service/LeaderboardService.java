package service;

import dao.DBConnection;
import model.LeaderboardEntry;
import java.sql.*;
import java.util.*;

public class LeaderboardService {

    public List<LeaderboardEntry> top(int limit) throws SQLException {

        List<LeaderboardEntry> list = new ArrayList<>();

        Connection con = DBConnection.getConnection();

        String query = "SELECT user_id, username, xp FROM users ORDER BY xp DESC LIMIT ?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, limit);

        ResultSet rs = ps.executeQuery();

        int rank = 1;

        while (rs.next()) {
            int id = rs.getInt("user_id");
            String name = rs.getString("username");
            int xp = rs.getInt("xp");

            LeaderboardEntry entry = new LeaderboardEntry(rank, id, name, xp, 0);
            list.add(entry);

            rank++;
        }

        con.close();

        return list;
    }
}
