package service;
import dao.ProgressDAO;
import dao.SubmissionDAO;
import model.*;
import java.sql.SQLException;
import java.util.List;

public class ProgressService {
    private final ProgressDAO progressDAO=new ProgressDAO();
    private final SubmissionDAO submissionDAO=new SubmissionDAO();
    public UserProgress getProgress(int userId)throws SQLException{
    	return progressDAO.getProgress(userId);
    	}
    public List<Submission> history(int userId)throws SQLException{
    	return submissionDAO.findByUser(userId);
    	}
}
