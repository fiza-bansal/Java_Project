package model;

public class Admin extends User {
    public Admin(int id, String username, String email, String hash, int xp) {
        super(id, username, email, hash, "ADMIN", xp);
    }
    
    @Override public String getDashboardLabel() {
        return "[ADMIN] " + super.getDashboardLabel();
    }
}
