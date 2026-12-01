package course.model;

import java.sql.SQLOutput;

public class TestCaseCreation {

    public static void main(String[] args) {
        TestCase[] testCases  = {
                new TestCase(1, "Check name of user", TestStatus.PASSED),
                new TestCase(2, "Check age of user", TestStatus.FAILED),
                new TestCase(3, "Check gender of user", TestStatus.SKIPPED),
                new TestCase(4, "Check gender of user", TestStatus.NOT_RUN),
                new TestCase(5, "Check ..1", TestStatus.NOT_RUN),
                new TestCase(6, "Check ..2", TestStatus.NOT_RUN),
                new TestCase(7, "Check ..3", TestStatus.SKIPPED),
                new TestCase(8, "Check ..4", TestStatus.SKIPPED),
                new TestCase(9, "Check ..5", TestStatus.SKIPPED),
                new TestCase(10, "Check ..6", TestStatus.SKIPPED),
                new TestCase(11, "Check ..7", TestStatus.FAILED)

        };

        ResultPrinter[] printers = {
                new DetailedPrinter(),
                new ShortPrinter()
        };

        for (ResultPrinter printer : printers) {

            for (TestCase testCase : testCases) {
                System.out.println(printer.format(testCase));
                System.out.println("-------------------");
            }
        }

        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------");

        int passed = 0;
        int failed = 0;
        int skipped = 0;
        int notRun = 0;

        for (TestCase testCase : testCases) {
            switch (testCase.getStatus()) {

                case PASSED:
                    passed++;
                    break;

                case FAILED:
                    failed++;
                    break;

                case SKIPPED:
                    skipped++;
                    break;

                case NOT_RUN:
                    notRun++;
                    break;
            }
        }
        System.out.println("Passed test cases = " + passed);
        System.out.println("Failed test cases = " + failed);
        System.out.println("Skipped test cases = " + skipped);
        System.out.println("NotExecuted test cases = " + notRun);
    }
}
