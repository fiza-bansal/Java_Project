package dao;
import model.UserProgress;
import java.sql.*;
public class ProgressDAO {
    public void recordAccepted(int userId,int problemId,int xp)throws SQLException{
        try(Connection c=DBConnection.getConnection()){
            c.setAutoCommit(false);
            try(PreparedStatement p=c.prepareStatement("INSERT IGNORE INTO user_progress(user_id,problem_id,xp_awarded) VALUES(?,?,?)")){
                p.setInt(1,userId);p.setInt(2,problemId);p.setInt(3,xp);
                int inserted=p.executeUpdate();
                if(inserted>0)try(PreparedStatement u=c.prepareStatement("UPDATE users SET xp=xp+? WHERE user_id=?")){
                    u.setInt(1,xp);u.setInt(2,userId);u.executeUpdate();
                }
                c.commit();
            }catch(SQLException e){c.rollback();throw e;}
        }
    }
    public UserProgress getProgress(int userId)throws SQLException{
        String q="SELECT COUNT(DISTINCT problem_id) solved,(SELECT COUNT(*) FROM submissions WHERE user_id=?) submissions, u.xp FROM users u LEFT JOIN user_progress p ON p.user_id=u.user_id WHERE u.user_id=? GROUP BY u.user_id,u.xp";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){
            p.setInt(1,userId);p.setInt(2,userId);try(ResultSet r=p.executeQuery()){if(r.next())return new UserProgress(userId,r.getInt("solved"),r.getInt("submissions"),r.getInt("xp"));}
        }return new UserProgress(userId,0,0,0);
    }
}
