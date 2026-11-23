package service;
import dao.DBConnection;
import model.LeaderboardEntry;
import java.sql.*;
import java.util.*;
public class LeaderboardService {
    public List<LeaderboardEntry> top(int limit)throws SQLException{
        List<LeaderboardEntry> list=new ArrayList<>();
        String q="SELECT u.user_id,u.username,u.xp,COUNT(p.problem_id) solved FROM users u LEFT JOIN user_progress p ON p.user_id=u.user_id GROUP BY u.user_id,u.username,u.xp ORDER BY u.xp DESC,solved DESC LIMIT ?";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){
            p.setInt(1,limit);try(ResultSet r=p.executeQuery()){int rank=1;while(r.next())list.add(new LeaderboardEntry(rank++,r.getInt("user_id"),r.getString("username"),r.getInt("xp"),r.getInt("solved")));}
        }return list;
    }
}
