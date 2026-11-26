package service;
import dao.ProblemDAO;
import model.Problem;
import java.sql.SQLException;
import java.util.*;
public class ProblemService {
    private final ProblemDAO dao=new ProblemDAO();
    
    public List<Problem> all()throws SQLException{
    	return dao.findAll();
    	}
    public Optional<Problem> get(int id)throws SQLException{
    	return dao.findById(id);
    	}
    public List<Problem> search(String keyword,String difficulty)throws SQLException{
    	return dao.search(keyword,difficulty);
    	}
}
