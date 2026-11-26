package dao;
import model.Problem;
import java.sql.*;
import java.util.*;
public class ProblemDAO {
	
    public List<Problem> findAll() throws SQLException {
    	
        List<Problem> list=new ArrayList<>();
        
        try(Connection c=DBConnection.getConnection();
        		PreparedStatement p=c.prepareStatement("SELECT * FROM problems ORDER BY problem_id");
        		ResultSet r=p.executeQuery()){
            while(r.next())list.add(map(r));
        }
        return list;
    }
    public Optional<Problem> findById(int id)throws SQLException{
        try(Connection c=DBConnection.getConnection();
        		PreparedStatement p=c.prepareStatement("SELECT * FROM problems WHERE problem_id=?")){
            p.setInt(1,id);
            try(ResultSet r=p.executeQuery()){
            	if(r.next())return Optional.of(map(r));
            	}
        }
        return Optional.empty();
    }
    public List<Problem> search(String keyword,String difficulty)throws SQLException{
        List<Problem> out=new ArrayList<>();
        
        String q="SELECT * FROM problems WHERE title LIKE ? AND (?='ALL' OR difficulty=?) ORDER BY problem_id";
        try(Connection c=DBConnection.getConnection();
        		PreparedStatement p=c.prepareStatement(q)){
            p.setString(1,"%"+keyword+"%");
            p.setString(2,difficulty);
            p.setString(3,difficulty);
            try(ResultSet r=p.executeQuery()){
            	while(r.next())out.add(map(r));
            	}
        }
        return out;
    }
    private Problem map(ResultSet r)throws SQLException{
    	return new Problem(r.getInt("problem_id"),
    			r.getString("title"),
    			r.getString("description"),
    			r.getString("difficulty"),
    			r.getString("sample_input"),
    			r.getString("sample_output"),
    			r.getInt("xp"));
    	}
}
