package service;
import dao.UserDAO;
import model.User;
import java.sql.SQLException;

public class UserService {
    private final UserDAO dao=new UserDAO();
    
    public User getProfile(int id)throws SQLException{
    	return dao.findById(id).orElse(null);
    	}
}
