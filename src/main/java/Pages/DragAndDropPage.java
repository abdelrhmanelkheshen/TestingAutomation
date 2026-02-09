package Pages;

import Utils.SeleniumFramework.Framework;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DragAndDropPage {
    private Framework myFramework;
    private String URL;
    private final By locationALocator = By.cssSelector("div.column#column-a");
    private final By locationBLocator = By.cssSelector("div.column#column-b");
    private final By LocBHeaderLocator = By.cssSelector("div.column#column-b header ");
    private final By LocAHeaderLocator = By.cssSelector("div.column#column-a header ");
    public DragAndDropPage(String requiredURL , WebDriver driver)
    {
        this.URL = requiredURL;
        myFramework = new Framework(driver);
        myFramework.WaitImplicitly(5);
        myFramework.navigateToWebsite(this.URL);
    }
    public void swapBetweenTwoLocations()
    {
        myFramework.dragAndDropBetweenTwoElements(locationALocator , locationBLocator);
    }
    public String readHeaderA()
    {
        return myFramework.readElement(LocAHeaderLocator);
    }
    public String readHeaderB()
    {
        return myFramework.readElement(LocBHeaderLocator);
    }
    public void closePage()
    {
        myFramework.closeCurrentWindow();
    }
    public String readURL()
    {
        return myFramework.getWebsiteURL();
    }
}

