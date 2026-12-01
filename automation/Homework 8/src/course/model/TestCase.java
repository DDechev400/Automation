package course.model;

import java.util.Objects;
import java.util.Random;

public class TestCase {

    private int id;
    private String title;
    private TestStatus status;
    private static int testCaseCounter = 0; //added counter
    private int ms;

    public TestCase(int id, String title, TestStatus status) {
        this.id = id;
        this.title = title;
        this.status = status;
        testCaseCounter = testCaseCounter + 1;
        Random r = new Random();
        this.ms = (r.nextInt(401) + 100);


    }

    public int getTestCaseCounterInt() {
        return testCaseCounter;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public TestStatus getStatus() {
        return status;
    }

    public void setStatus(TestStatus newStatus) {
        if (Objects.equals(newStatus, TestStatus.PASSED) || Objects.equals(newStatus, TestStatus.FAILED) || Objects.equals(newStatus, TestStatus.SKIPPED) || Objects.equals(newStatus, TestStatus.NOT_RUN)) {
            this.status = newStatus;

        }
        else {
            throw new IllegalArgumentException("Input status:" + newStatus + " is not allowed. Allowed statuses are PASSED/FAILED/SKIPPED/NOT_RUN");
        }
    }

    /*public String describe() {
        return "#" + id + " " + title + " [" + status + "]";
    }*/

    /*public String getTestCaseStatus() {
        return "Test case with ID: " + id + " and Title: " + title + " is with status " + status + " and ms: " + ms;
    }*/

    /*public String getTestCaseCounter() {
        return "Test cases created so far: " + testCaseCounter;
    }*/
}
