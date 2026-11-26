package service;
import dao.UserDAO;
import model.User;
import util.PasswordUtil;
import util.ValidationUtil;
import exception.AuthenticationException;
import java.sql.SQLException;

public class AuthService {
    private final UserDAO dao=new UserDAO();
    
    public User register(String username,String email,String password)throws AuthenticationException,SQLException{
        if(!ValidationUtil.validUsername(username))throw new AuthenticationException
        ("Username must be 3-20 characters (letters, digits or underscore).");
        
        if(!ValidationUtil.validEmail(email))throw new AuthenticationException
        ("Enter a valid email.");
        
        if(password==null||password.length()<6)throw new AuthenticationException
        ("Password must contain at least 6 characters.");
        
        if(dao.findByEmail(email).isPresent())throw new AuthenticationException
        ("Email is already registered.");
        
        User u=new User(0,username,email,PasswordUtil.hash(password),"USER",0);
        int id=dao.create(u);
        u.setUserId(id);
        return u;
    }
    public User login(String email,String password)throws AuthenticationException,SQLException{
        User u=dao.findByEmail(email).orElseThrow(()->new AuthenticationException
        		("Invalid email or password."));
        
        if(!u.getPasswordHash().equals(PasswordUtil.hash(password)))throw new AuthenticationException
        ("Invalid email or password.");
        return u;
    }
}
