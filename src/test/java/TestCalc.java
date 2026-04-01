import org.testng.Assert;
import org.testng.annotations.Test;

public class TestCalc {
    @Test
    public void testAdd() {
        int result = 2 + 3;
        Assert.assertEquals(result, 5);
        System.out.println("Test Passed: 2 + 3 = 5");
    }
}
