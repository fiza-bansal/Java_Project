package dao;
import model.User;
import java.sql.*;
import java.util.Optional;
public class UserDAO {
    public int create(User u) throws SQLException {
        String q="INSERT INTO users(username,email,password_hash,role,xp) VALUES(?,?,?,'USER',0)";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q,Statement.RETURN_GENERATED_KEYS)){
            p.setString(1,u.getUsername());p.setString(2,u.getEmail());p.setString(3,u.getPasswordHash());p.executeUpdate();
            try(ResultSet r=p.getGeneratedKeys()){if(r.next())return r.getInt(1);}
        } return -1;
    }
    public Optional<User> findByEmail(String email) throws SQLException {
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM users WHERE email=?")){
            p.setString(1,email);try(ResultSet r=p.executeQuery()){if(r.next())return Optional.of(map(r));}
        }return Optional.empty();
    }
    public Optional<User> findById(int id) throws SQLException {
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM users WHERE user_id=?")){
            p.setInt(1,id);try(ResultSet r=p.executeQuery()){if(r.next())return Optional.of(map(r));}
        }return Optional.empty();
    }
    public void updateXp(int userId,int xp) throws SQLException {
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("UPDATE users SET xp=xp+? WHERE user_id=?")){
            p.setInt(1,xp);p.setInt(2,userId);p.executeUpdate();
        }
    }
    private User map(ResultSet r)throws SQLException{return new User(r.getInt("user_id"),r.getString("username"),r.getString("email"),r.getString("password_hash"),r.getString("role"),r.getInt("xp"));}
}
