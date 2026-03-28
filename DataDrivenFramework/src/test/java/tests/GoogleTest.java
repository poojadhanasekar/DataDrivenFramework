package tests;

import base.BaseTest;
import utils.ExcelUtils;

import org.openqa.selenium.By;
import org.testng.annotations.*;

public class GoogleTest extends BaseTest {

    @DataProvider(name = "testData")
    public Object[][] getData() {
        return ExcelUtils.getData("testdata.xlsx", "Sheet1");
    }

    @Test(dataProvider = "testData")
    public void searchTest(String keyword) throws InterruptedException {

        driver.findElement(By.name("q")).sendKeys(keyword);
        Thread.sleep(2000);
    }
}
