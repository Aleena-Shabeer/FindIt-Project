public class Session {
    private static String username;
    private static String role;

    public static void login(String user, String userRole) {
        username = user;
        role = userRole;
    }

    public static void logout() {
        username = null;
        role = null;
    }

    public static boolean isLoggedIn() {
        return username != null;
    }

    public static boolean isAdmin() {
        return "Admin".equals(role);
    }

    public static String getUsername() {
        return username;
    }
}