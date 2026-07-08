package stepdefinition;

import maintests.MainTest;
import io.cucumber.java.After;

public class CommonSteps extends MainTest {
    @After(order = 0)
    public void tearDown() {
        super.tearDown();
    }
}