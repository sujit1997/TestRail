package testrail;

import java.util.ResourceBundle;

public class TestRailUtils {

    private static final ResourceBundle rb =
            ResourceBundle.getBundle("config");

    public static int getCaseIdFromMethod(String methodName) {

        try {
            String caseId =
                    rb.getString("testrail.mapping." + methodName);

            return Integer.parseInt(caseId.replace("C", ""));
        } catch (Exception e) {
            return -1; // no mapping found
        }
    }
}
