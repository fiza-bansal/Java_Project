package model;

public final class Difficulty {
	
    private Difficulty() {}
    public static final String EASY = "EASY";
    public static final String MEDIUM = "MEDIUM";
    public static final String HARD = "HARD";
    
    public static boolean isValid(String value) {
        return value != null && (EASY.equalsIgnoreCase(value) ||
            MEDIUM.equalsIgnoreCase(value) || HARD.equalsIgnoreCase(value));
    }
}
