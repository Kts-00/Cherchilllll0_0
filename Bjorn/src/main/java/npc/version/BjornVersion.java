package npc.version;

public final class BjornVersion {

    private BjornVersion() {}

    // Server
    public static final String GAME = "Hytale";
    public static final String SERVER_VERSION = "0.7.7";
    public static final String FUTURE_VERSION = "0.7.7";

    // Java
    public static final int JAVA_VERSION = 25;
    public static final String JAVA_DISTRIBUTION = "Temurin";

    // API
    public static final String API_TYPE = "Official Hytale Server API";
    public static final String API_JAR = "HytaleServer.jar";

    // Plugin
    public static final String NPC_ID = "bjorn";
    public static final String NAMESPACE = "EldNpc";
    public static final String PLUGIN_VERSION = "1.0.0";

    public static String getTechnicalInfo() {
        return GAME + " " + SERVER_VERSION
                + " | Java " + JAVA_VERSION
                + " | " + API_TYPE;
    }
}
