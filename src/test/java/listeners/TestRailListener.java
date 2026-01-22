package listeners;

import org.testng.*;
import testrail.*;

public class TestRailListener implements ITestListener {

    private void updateResult(ITestResult result, int status) {

        String methodName = result.getMethod().getMethodName();
        int caseId = TestRailUtils.getCaseIdFromMethod(methodName);

        if (caseId == -1) {
            System.out.println(
                    "No TestRail mapping found for: " + methodName);
            return;
        }

        String comment = result.getThrowable() == null
                ? "Test Passed"
                : result.getThrowable().toString();

        TestRailManager.addResultForCase(
                caseId, status, comment);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        updateResult(result, TestRailStatus.PASSED);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        updateResult(result, TestRailStatus.FAILED);
    }
}
