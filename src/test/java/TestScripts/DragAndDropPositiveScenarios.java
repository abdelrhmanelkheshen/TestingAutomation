package TestScripts;

import Pages.DragAndDropPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class DragAndDropPositiveScenarios {
    DragAndDropPage dragAndDrop;

    @Parameters({"browser" , "url"})
    @BeforeClass
    public void setUp(String browser , String link)
    {
        System.out.println(browser);
        switch(browser)
        {
            case "Chrome" -> dragAndDrop = new DragAndDropPage(link , new ChromeDriver());
            case "Edge" -> dragAndDrop = new DragAndDropPage(link , new EdgeDriver());
            case "FireFox" -> dragAndDrop = new DragAndDropPage(link , new FirefoxDriver());
        }
    }
    @AfterClass
    public void afterClassMethod()
    {
        System.out.println("Closing");
        dragAndDrop.closePage();
    }
    @Test
    public void TC01()
    {
        dragAndDrop.swapBetweenTwoLocations();
        String actualBHeader = dragAndDrop.readHeaderB();
        String actualAHeader = dragAndDrop.readHeaderA();
        String expectedBHeader = "A";
        String expectedAHeader = "B";

        Assert.assertEquals(actualBHeader,expectedBHeader);

        Assert.assertEquals(actualAHeader,expectedAHeader);

    }
}
