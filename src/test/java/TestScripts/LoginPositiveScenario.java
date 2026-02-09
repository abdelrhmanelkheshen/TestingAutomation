package TestScripts;

import Pages.LoginPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class LoginPositiveScenario {

    LoginPage login;
    @Parameters({"browser" , "url"})
    @BeforeClass
    public void setUp(String name , String link)
    {
        System.out.println(name);
        if (name.equals("Chrome"))
        {
            login = new LoginPage(link
                    , new ChromeDriver());
        }
        else if(name.equals("Edge"))
        {
            login = new LoginPage(link
                    , new EdgeDriver());
        }
        else if(name.equals("FireFox"))
        {
            login = new LoginPage(link,
                    new FirefoxDriver());
        }
    }
    @AfterClass
    public void afterClassMethod()
    {
        System.out.println("Closing");
        login.closePage();
    }
    @Test
    public void TC01()
    {
        login.performLogin("tomsmith" , "SuperSecretPassword!");

        String expectedMessage = "You logged into a secure area!";
        String actualMessage = login.readText();

        String expectedURL = "https://the-internet.herokuapp.com/secure";
        String actualURL = login.readURL();

        Assert.assertEquals(actualURL , expectedURL);

        Assert.assertTrue(actualMessage.contains(expectedMessage));

    }
}
