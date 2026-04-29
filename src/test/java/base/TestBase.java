package base;

import manager.AppManager;
import org.junit.Before;

public class TestBase {
    protected AppManager app;

    @Before
    public void setUp() {
        app = AppManager.getInstance();
    }
}