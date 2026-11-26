package model;
public class User {
    private int userId;
    private String username, email, passwordHash, role;
    private int xp;
    private static int registeredUsers;
    
    public User() {
    	registeredUsers++;
    	}
    public User(int userId, String username, String email, String passwordHash, String role, int xp) {
        this.userId=userId; 
        this.username=username; 
        this.email=email;
        this.passwordHash=passwordHash; 
        this.role=role; 
        this.xp=xp; registeredUsers++;
    }
    public int getUserId(){
    	return userId;
    	}
    public void setUserId(int v){
    	this.userId=v;
    	}
    public String getUsername(){
    	return username;
    	}
    public void setUsername(String v){
    	this.username=v;
    	}
    public String getEmail(){
    	return email;
    	}
    public void setEmail(String v){
    	this.email=v;
    	}
    public String getPasswordHash(){
    	return passwordHash;
    	}
    public void setPasswordHash(String v){
    	this.passwordHash=v;
    	}
    public String getRole(){
    	return role;
    	}
    public void setRole(String v){
    	this.role=v;
    	}
    public int getXp(){
    	return xp;
    	}
    public void setXp(int v){
    	this.xp=v;
    	}
    public static int getRegisteredUsers(){
    	return registeredUsers;
    	}
    public String getDashboardLabel(){
    	return username + " | XP: " + xp;
    	}
}
