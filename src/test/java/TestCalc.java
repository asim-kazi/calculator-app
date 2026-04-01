import org.testng.Assert;
import org.testng.annotations.Test;

public class TestCalc {
    
    @Test
    public void testAddition() {
        Assert.assertEquals(Calculator.add(10, 5), 15);
        System.out.println("✅ Addition Test Passed!");
    }

    @Test
    public void testSubtraction() {
        Assert.assertEquals(Calculator.subtract(10, 5), 5);
        System.out.println("✅ Subtraction Test Passed!");
    }
}
