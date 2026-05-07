package tests;

import manager.AppManager;
import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        LoginTest.class,
        CreateTaskTest.class,
        DeleteTaskTest.class
})
public class AllTestsRunner {

    @AfterClass
    public static void tearDownAll() {
        System.out.println("Все тесты завершены.");
        AppManager.getInstance().stop();
    }
}