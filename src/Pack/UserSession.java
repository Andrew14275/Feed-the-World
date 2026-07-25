package Pack;

public class UserSession {
    public static String username = "";
    public static String name = "";
    public static String email = "";
    public static boolean isLoggedIn = false;
    
    // Call this when the user clicks Logout
    public static void clearSession() {
        username = "";
        name = "";
        email = "";
        isLoggedIn = false;
    }
}