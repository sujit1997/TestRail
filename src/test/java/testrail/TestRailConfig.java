package testrail;

import java.util.ResourceBundle;

public class TestRailConfig {

    private static final ResourceBundle rb =
            ResourceBundle.getBundle("config");

    public static String URL = rb.getString("testrail.url");
    public static String USERNAME = rb.getString("testrail.username");
    public static String API_KEY = rb.getString("testrail.apikey");
    public static int RUN_ID =
            Integer.parseInt(rb.getString("testrail.runid"));
}
