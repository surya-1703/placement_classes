class ApplicationConfig {

    // Static variables
    static String appName;
    static String version;
    static int maxSessions;

    // Static block
    static {
        appName = "SmartApp";
        version = "2.0";
        maxSessions = 100;

        System.out.println("Configuration Initialized!");
    }

    // Static method to display configuration details
    static void displayConfig() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }

    // Static method to check version
    static boolean checkVersion(String requiredVersion) {

        return version.equals(requiredVersion);
    }
}

public class ApplicationConfigDemo {

    public static void main(String[] args) {

        // Display configuration details
        ApplicationConfig.displayConfig();

        System.out.println();

        // Check version compatibility
        String requiredVersion = "2.0";

        if (ApplicationConfig.checkVersion(requiredVersion)) {
            System.out.println("Version " + requiredVersion + " is supported.");
        } else {
            System.out.println("Version " + requiredVersion + " is not supported.");
        }
    }
}