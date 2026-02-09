package Pages;

import Utils.SeleniumFramework.Framework;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private Framework myFramework;
    private String URl;
    private final By usernameLocator = By.id("username");
    private final By passwordLocator = By.id("password");
    private final By loginButtonLocator = By.cssSelector("i.fa.fa-2x");
    private final By successMessageLocator = By.cssSelector("#flash");
    public LoginPage(String requiredURL , WebDriver driver)
    {
        this.URl = requiredURL;
        myFramework = new Framework(driver);
        myFramework.WaitImplicitly(5);
        myFramework.navigateToWebsite(this.URl);
    }
    public void writeUsername(String username)
    {
        myFramework.sendKeysToElement(usernameLocator , username);
    }
    public void writePassword(String password)
    {
        myFramework.sendKeysToElement(passwordLocator , password);
    }
    public void clickLogin()
    {
        myFramework.pressButton(loginButtonLocator);
    }
    public String readText()
    {
        return myFramework.readElement(successMessageLocator);
    }
    public void performLogin(String username , String password)
    {
        writeUsername(username);
        writePassword(password);
        clickLogin();
    }
    public String readURL()
    {
       return myFramework.getWebsiteURL();
    }
    public void closePage()
    {
        myFramework.closeCurrentWindow();
    }
}
