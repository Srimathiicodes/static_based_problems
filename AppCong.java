
class AppConfiguration {

    // Static variables
    static String appName;
    static String version;
    static int maxSessions;

    // Static block
    static {

        appName = "Career Analyzer";
        version = "1.0";
        maxSessions = 100;

        System.out.println("Application Configuration Loaded");
    }

    // Static method
    static void displayConfiguration() {

        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }

    // Static method
    static void checkVersion(String requiredVersion) {

        if (version.equals(requiredVersion)) {

            System.out.println("Version Supported");

        } else {

            System.out.println("Version Not Supported");
        }
    }
}

public class AppCong {

    public static void main(String[] args) {

        AppConfiguration.displayConfiguration();

        System.out.println();

        AppConfiguration.checkVersion("1.0");

        AppConfiguration.checkVersion("2.0");
    }
}
