package dao;
import model.Submission;
import java.sql.*;
import java.util.*;
public class SubmissionDAO {
    public int save(Submission s)throws SQLException{
        String q="INSERT INTO submissions(user_id,problem_id,language,source_code,status,details) VALUES(?,?,?,?,?,?)";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q,Statement.RETURN_GENERATED_KEYS)){
            p.setInt(1,s.getUserId());p.setInt(2,s.getProblemId());p.setString(3,s.getLanguage());p.setString(4,s.getSourceCode());p.setString(5,s.getStatus());p.setString(6,s.getDetails());p.executeUpdate();
            try(ResultSet r=p.getGeneratedKeys()){if(r.next())return r.getInt(1);}
        }return -1;
    }
    public List<Submission> findByUser(int userId)throws SQLException{
        List<Submission> list=new ArrayList<>();
        String q="SELECT * FROM submissions WHERE user_id=? ORDER BY submitted_at DESC";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){
            p.setInt(1,userId);try(ResultSet r=p.executeQuery()){while(r.next())list.add(new Submission(r.getInt("submission_id"),userId,r.getInt("problem_id"),r.getString("source_code"),r.getString("language"),r.getString("status"),r.getString("details"),r.getTimestamp("submitted_at").toLocalDateTime()));}
        }return list;
    }
}
