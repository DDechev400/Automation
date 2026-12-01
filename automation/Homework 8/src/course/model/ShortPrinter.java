package course.model;

public class ShortPrinter extends ResultPrinter{

    @Override
    public String format(TestCase newTestCase) {
        return newTestCase.getTitle() + " " + newTestCase.getStatus();
    }
}
