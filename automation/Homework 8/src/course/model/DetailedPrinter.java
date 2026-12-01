package course.model;

public class DetailedPrinter extends ResultPrinter{

    @Override
    public String format(TestCase newTestCase) {
        return "Id = " + newTestCase.getId() + ", Title = " + newTestCase.getTitle() + ", Status = " + newTestCase.getStatus();
    }
}
