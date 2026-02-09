/*
    Author : Abdelrhman El Kheshen
    Date : 11 / 01 / 2026
    Details : Java file that contains all APIs needed in Selenium to implement Automated Tests
*/
package Utils.SeleniumFramework;

/*Importing/Including necessary libraries needed*/
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;


public class Framework {

    /*
        Declaring Private [So no-one can access it out of the class scope]
        member of Type[WebDriver] to open any browser needed
    */
    private WebDriver browser_;
    /*
        Declaring Private [So no-one can access it out of the class scope]
        member of Type[Actions] to simulate person's actions
        such as moving the mouse or using the keyboard
    */
    private Actions action;
    /*
        Enum to store events type that we use to check in explicit and fluent wait
    */
    public enum EventType {
        visibilityOfElementLocatedBy,
        invisibilityOfElementLocated,
        elementToBeClickable,
        alertIsPresent,
        frameToBeAvailableAndSwitchToIt,
        stalenessOf,
        elementToBeSelected,
        and
    }
    /*
        Enum to store keyboard buttons to use with actions api to simulate using them in selenium
    */
    public enum KeyboardLetters
    {
        NUMBER_0,
        NUMBER_1,
        NUMBER_2,
        NUMBER_3,
        NUMBER_4,
        NUMBER_5,
        NUMBER_6,
        NUMBER_7,
        NUMBER_8,
        NUMBER_9,
        ESC_BUTTON,
        F1_BUTTON,
        F2_BUTTON,
        F3_BUTTON,
        F4_BUTTON,
        F5_BUTTON,
        F6_BUTTON,
        F7_BUTTON,
        F8_BUTTON,
        F9_BUTTON,
        F10_BUTTON,
        F11_BUTTON,
        F12_BUTTON,
        DELETE_BUTTON,
        BACKSPACE_BUTTON,
        ENTER_BUTTON,
        SHIFT_BUTTON,
        ARROW_UP,
        ARROW_DOWN,
        ARROW_LEFT,
        ARROW_RIGHT,
        CTRL_BUTTON,
        FN_BUTTON,
        ALT_BUTTON,
    }
    /*
        Signature : Framework(WebDriver)
        Parameters In: WebDriver [ Type of browser wanted ]
        Parameters Out: Null
        Details :  Parameterized [With-Args] Constructor to initialize our WebDriver Element with required browser
        whether it's chrome or edge or etc. ,and to initialize the Actions element to use in our code
    */
    public Framework(WebDriver browser)
    {
        this.browser_ = browser;
        this.action = new Actions(browser_);
    }
    /*
        Signature : getBrowser()
        Parameters In: Null
        Parameters Out: WebDriver
        Details :  Return the type of browser used
    */
    public WebDriver getBrowser()
    {
        return this.browser_;
    }
    /*
        Signature : navigateToWebsite(final String)
        Parameters In : String [ url or website link wanted ]
        Parameters Out : Null
        Details : API to open certain website
    */
    public void navigateToWebsite(final String url)
    {
        browser_.navigate().to(url);
    }
    /*
       Signature : openWebsite(final String)
       Parameters In : String [ url or website link wanted ]
       Parameters Out : Null
       Details : API to open certain website
   */
    public void openWebsite(final String url)
    {
        browser_.get(url);
    }
    /*
       Signature : getWebsiteURL()
       Parameters In : Null
       Parameters Out : String [ Website URL/Link ]
       Details : API to retrieve certain website url/link
   */
    public String getWebsiteURL()
    {
        return browser_.getCurrentUrl();
    }
    /*
       Signature : getWebsiteTitle()
       Parameters In : Null
       Parameters Out : String [ Website Title ]
       Details : API to retrieve certain website title
   */
    public String getWebsiteTitle()
    {
        return browser_.getTitle();
    }
    /*
       Signature : getWebsiteSourceCode()
       Parameters In : Null
       Parameters Out : String [ Website source code [HTML] ]
       Details : API to retrieve certain website source code [HTML]
   */
    public String getWebsiteSourceCode()
    {
        return browser_.getPageSource();
    }
    /*
       Signature : getWebsiteId()
       Parameters In : Null
       Parameters Out : String [ Website ID ]
       Details : API to retrieve certain website ID
   */
    public String getWebsiteId()
    {
        return browser_.getWindowHandle();
    }
    /*
       Signature : getWebsitesId()
       Parameters In : Null
       Parameters Out : Set<String> [ Many Websites ID ]
       Details : API to retrieve websites ID
    */
    public Set<String> getWebsitesId()
    {
        return browser_.getWindowHandles();
    }
    /*
       Signature : closeCurrentWindow()
       Parameters In : Null
       Parameters Out : Null
       Details : API to close current open tab
    */
    public void closeCurrentWindow()
    {
        browser_.close();
    }
    /*
       Signature : closeCertainWindow(String)
       Parameters In : String [ Website URL/Link ]
       Parameters Out : Null
       Details : API to close certain tab
    */
    public void closeCertainWindow(final String url)
    {
        navigateToWebsite(url);
        browser_.close();
    }
    /*
       Signature : closeALLWindows()
       Parameters In : Null
       Parameters Out : Null
       Details : API to close all open tabs / In other words close the browser
    */
    public void closeALLWindows()
    {
        browser_.quit();
    }
    /*
       Signature : navigateBack()
       Parameters In : Null
       Parameters Out : Null
       Details : API to return one step back / In other words to the previous page
    */
    public void navigateBack()
    {
        browser_.navigate().back();
    }
    /*
       Signature : navigateForward()
       Parameters In : Null
       Parameters Out : Null
       Details : API to go one step forward / In other words to the next page
    */
    public void navigateForward()
    {
        browser_.navigate().forward();
    }
    /*
       Signature : refreshPage()
       Parameters In : Null
       Parameters Out : Null
       Details : API to refresh the page
    */
    public void refreshPage()
    {
        browser_.navigate().refresh();
    }
    /*
       Signature : findElement(final By)
       Parameters In : By [ Locator of the element ]
       Parameters Out : WebElement [ HTML Element ]
       Details : API to find any element found in the DOM [ HTML ] and it returns WebElement
    */
    public WebElement findElement(final By locator)
    {
        return browser_.findElement(locator);
    }
    /*
       Signature : findElements(final Set<By>)
       Parameters In : Set<By> [ Locator of the elements ]
       Parameters Out : List<WebElement> [ HTML Element ]
       Details : API to find any elements found in the DOM [ HTML ] and it returns list of WebElement
    */
    public List<WebElement> findElements(final Set<By> locator)
    {
        byte index = 0;
        List<WebElement> list = new ArrayList<WebElement>();
        for(By element : locator)
        {
            list.set(index, findElement(element));
            index++;
        }
        return list;
    }
    /*
       Signature : sendKeysToElement(final By ,final String)
       Parameters In : By [ Locator of the element ]
                       String [ Key/Text to be sent or written in the element ]
       Parameters Out : Null
       Details : API to send text or keys in the element provided
    */
    public void sendKeysToElement(final By locator ,final String key)
    {
        clearElement(locator);
        findElement(locator).sendKeys(key);
    }
    /*
       Signature : clearElement(final By)
       Parameters In : By [ Locator of the element ]
       Parameters Out : Null
       Details : API to clear text found in the element
    */
    public void clearElement(final By locator)
    {
        findElement(locator).clear();
    }
    /*
       Signature : readElement(final By)
       Parameters In : By [ Locator of the element ]
       Parameters Out : String [ Text in the element ]
       Details : API to read/return text found in the element
    */
    public String readElement(final By locator)
    {
        return findElement(locator).getText();
    }
    /*
       Signature : pressButton(final By)
       Parameters In : By [ Locator of the element ]
       Parameters Out : Null
       Details : API to press/click the button
    */
    public void pressButton(final By locator)
    {
        findElement(locator).click();
    }
    /*
       Signature : createObjectDropDownMenu(final By)
       Parameters In : By [ Locator of the element ]
       Parameters Out : Select
       Details : API to create a dropDown menu from type [ Select ]
    */
    private Select createObjectDropDownMenu(final By locator)
    {
        return new Select(findElement(locator));
    }
    /*
       Signature : selectByIndexDropDownMenu(final By , final int)
       Parameters In : By [ Locator of the element ]
                       int [ Index ]
       Parameters Out : Null
       Details : API to select option in the menu based on its index
    */
    public void selectByIndexDropDownMenu(final By locator , final int index)
    {
        createObjectDropDownMenu(locator).selectByIndex(index);
    }
    /*
       Signature : selectByValueDropDownMenu(final By , final String)
       Parameters In : By [ Locator of the element ]
                       String [ Value ]
       Parameters Out : Null
       Details : API to select option in the menu based on its value
    */
    public void selectByValueDropDownMenu(final By locator , final String value)
    {
        createObjectDropDownMenu(locator).selectByValue(value);
    }
    /*
       Signature : selectByVisibleTextDropDownMenu(final By , final String)
       Parameters In : By [ Locator of the element ]
                       String [ Text ]
       Parameters Out : Null
       Details : API to select option in the menu based on text visible in the options
    */
    public void selectByVisibleTextDropDownMenu(final By locator , final String text)
    {
        createObjectDropDownMenu(locator).selectByVisibleText(text);
    }
    /*
       Signature : selectByContainsVisibleTextDropDownMenu(final By , final String)
       Parameters In : By [ Drop-Down Menu ]
                       String [ Text ]
       Parameters Out : Null
       Details : API to select option in the menu based on partial text visible in the options
    */
    public void selectByContainsVisibleTextDropDownMenu(final By locator ,final String text)
    {
        createObjectDropDownMenu(locator).selectByContainsVisibleText(text);;
    }
    /*
       Signature : isElementSelected(final By)
       Parameters In : By [ Locator of the element ]
       Parameters Out : boolean
                        [ True ( if selected ) / False ( if not selected ) ]
       Details : API to know whether an element is selected or not
    */
    public boolean isElementSelected(final By locator)
    {
        return findElement(locator).isSelected();
    }
    /*
       Signature : isElementEnabled(final By)
       Parameters In : By [ Locator of the element ]
       Parameters Out : String
       Details : API to know whether an element is enabled or not
    */
    public String isElementEnabled(final By locator)
    {
        String attribute;
        if(findElement(locator).isEnabled())
        {
            attribute = "Enabled\n";
        }
        else
        {
            attribute = "Not Enabled\n";
        }
        return attribute;
    }
    /*
       Signature : isElementDisplayed(final By)
       Parameters In : By [ Locator of the element ]
       Parameters Out : String
       Details : API to know whether an element is displayed or not
    */
    public String isElementDisplayed(final By locator)
    {
        String attribute;
        if(findElement(locator).isDisplayed())
        {
            attribute = "Not Hidden\n";
        }
        else
        {
            attribute = "Hidden\n";
        }
        return attribute;
    }
    /*
       Signature : WaitImplicitly(final long)
       Parameters In : long [ Seconds ]
       Parameters Out : Null
       Details : API to wait implicitly
    */
    public void WaitImplicitly(final long seconds)
    {
        browser_.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }
    /*
       Signature : WaitExplicitlyForAnEvent(final long , final EventType , final By)
       Parameters In : long [ Seconds ]
                       EventType [ Type of event to wait till fulfilled ]
                       By [ Locator of the element ]
       Parameters Out : Null
       Details : API to wait explicitly for certain event
    */
    public void WaitExplicitlyForAnEvent(final long seconds , final EventType event ,final By locator)
    {
        switch(event)
        {
            case visibilityOfElementLocatedBy -> new WebDriverWait(browser_,Duration.ofSeconds(seconds))
                               .until(ExpectedConditions.visibilityOfElementLocated(locator));
            case invisibilityOfElementLocated -> new WebDriverWait(browser_,Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.invisibilityOfElementLocated(locator));
            case elementToBeClickable -> new WebDriverWait(browser_,Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.elementToBeClickable(locator));
            case alertIsPresent -> new WebDriverWait(browser_,Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.alertIsPresent());
            case frameToBeAvailableAndSwitchToIt -> new WebDriverWait(browser_,Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
            case stalenessOf ->  new WebDriverWait(browser_,Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.stalenessOf(findElement(locator)));
            case elementToBeSelected -> new WebDriverWait(browser_,Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.elementToBeSelected(locator));
        }
    }
    /*
       Signature : WaitExplicitlyForTitle(final long , final String)
       Parameters In : long [ Seconds ]
                       String [ Title ]
       Parameters Out : Null
       Details : API to wait explicitly for the title to be matched with the website's title
    */
    public void WaitExplicitlyForTitle(final long seconds , final String title)
    {
        new WebDriverWait(browser_,Duration.ofSeconds(seconds))
                .until(ExpectedConditions.titleIs(title));
    }
    /*
       Signature : WaitFluentlyForAnEvent(final long , final EventType , final By , final String , final long)
       Parameters In : long [ Seconds ]
                       EventType [ Type of event to wait till fulfilled ]
                       By [ Locator of the element ]
                       String [ Message to be appeared ]
                       long [ Interval of time to poll ]
       Parameters Out : Null
       Details : API to wait fluently for certain event
    */
    public void WaitFluentlyForAnEvent(final long seconds , final EventType event
            ,final By locator , final String message , final long interval)
    {
        switch(event)
        {
            case visibilityOfElementLocatedBy -> new FluentWait<>(browser_)
                    .withTimeout(Duration.ofSeconds(seconds))
                    .withMessage(message)
                    .pollingEvery(Duration.ofMillis(interval))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
            case invisibilityOfElementLocated -> new FluentWait<>(browser_)
                    .withTimeout(Duration.ofSeconds(seconds))
                    .withMessage(message)
                    .pollingEvery(Duration.ofMillis(interval))
                    .until(ExpectedConditions.invisibilityOfElementLocated(locator));
            case elementToBeClickable -> new FluentWait<>(browser_)
                    .withTimeout(Duration.ofSeconds(seconds))
                    .withMessage(message)
                    .pollingEvery(Duration.ofMillis(interval))
                    .until(ExpectedConditions.elementToBeClickable(locator));
            case alertIsPresent -> new FluentWait<>(browser_)
                    .withTimeout(Duration.ofSeconds(seconds))
                    .withMessage(message)
                    .pollingEvery(Duration.ofMillis(interval))
                    .until(ExpectedConditions.alertIsPresent());
            case frameToBeAvailableAndSwitchToIt -> new FluentWait<>(browser_)
                    .withTimeout(Duration.ofSeconds(seconds))
                    .withMessage(message)
                    .pollingEvery(Duration.ofMillis(interval))
                    .until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
            case stalenessOf ->  new FluentWait<>(browser_)
                    .withTimeout(Duration.ofSeconds(seconds))
                    .withMessage(message)
                    .pollingEvery(Duration.ofMillis(interval))
                    .until(ExpectedConditions.stalenessOf(findElement(locator)));
            case elementToBeSelected -> new FluentWait<>(browser_)
                    .withTimeout(Duration.ofSeconds(seconds))
                    .withMessage(message)
                    .pollingEvery(Duration.ofMillis(interval))
                    .until(ExpectedConditions.elementToBeSelected(locator));
        }

    }
    /*
       Signature : WaitFluentlyForTitle(final long , final String , final long , final String)
       Parameters In : long [ Seconds ]
                       String [ Message to be appeared ]
                       long [ Interval of time to poll ]
                       String [ Title
       Parameters Out : Null
       Details : API to wait fluently for certain title to match website's title
    */
    public void WaitFluentlyForTitle(final long seconds
            , final String message , final long interval ,final String title)
    {
        new FluentWait<>(browser_)
                .withTimeout(Duration.ofSeconds(seconds))
                .withMessage(message)
                .pollingEvery(Duration.ofMillis(interval))
                .until(ExpectedConditions.titleIs(title));
    }
    /*
       Signature : setCurrentWindowMaxSize()
       Parameters In : Null
       Parameters Out : Null
       Details : API to set current tab Maximum size
    */
    public void setCurrentWindowMaxSize()
    {
        browser_.manage().window().maximize();
    }
    /*
       Signature : setCurrentWindowMinSize()
       Parameters In : Null
       Parameters Out : Null
       Details : API to set current tab Minimum size
    */
    public void setCurrentWindowMinSize()
    {
        browser_.manage().window().minimize();
    }
    /*
       Signature : setCurrentWindowFullScreen()
       Parameters In : Null
       Parameters Out : Null
       Details : API to set current tab to fullscreen
    */
    public void setCurrentWindowFullScreen()
    {
        browser_.manage().window().fullscreen();
    }
    /*
       Signature : getWindowSize()
       Parameters In : Null
       Parameters Out : Dimension [ Size of the Window ]
       Details : API to get/return current tab size
    */
    public Dimension getWindowSize()
    {
        return browser_.manage().window().getSize();
    }
    /*
           Signature : setCurrentWindowSize(final int , final int)
           Parameters In : int [ Width ]
                           int [ Height ]
           Parameters Out : Null
           Details : API to set current tab to specific size
    */
    public void setCurrentWindowSize(final int width ,final int height)
    {
        browser_.manage().window().setSize(new Dimension(width,height));
    }
    /*
       Signature : getCurrentWindowPosition()
       Parameters In : Null
       Parameters Out : Point [ Location of the Window ]
       Details : API to get/return current tab position
    */
    public Point getCurrentWindowPosition()
    {
        return browser_.manage().window().getPosition();
    }
    /*
           Signature : setCurrentWindowPosition(final int , final int)
           Parameters In : int [ Width ]
                           int [ Height ]
           Parameters Out : Null
           Details : API to set current tab to specific position
    */
    public void setCurrentWindowPosition(final int x ,final int y)
    {
        browser_.manage().window().setPosition(new Point(x,y));
    }
    /*
           Signature : findElementById(final String)
           Parameters In : String [ ID ]
           Parameters Out : By [ Locator ]
           Details : API to search for a specific element in the DOM [HTML] using id and return By Element
    */
    public By findElementById(final String id)
    {
        return By.id(id);
    }
    /*
           Signature : findElementByTagName(final String)
           Parameters In : String [ Tag Name ]
           Parameters Out : By [ Locator ]
           Details : API to search for a specific element in the DOM [HTML] using tag name and return By Element
    */
    public By findElementByTagName(final String tag)
    {
        return By.tagName(tag);
    }
    /*
           Signature : findElementByClassName(final String)
           Parameters In : String [ Class Name ]
           Parameters Out : By [ Locator ]
           Details : API to search for a specific element in the DOM [HTML] using class name and return By Element
    */
    public By findElementByClassName(final String className)
    {
        return By.className(className);
    }
    /*
           Signature : findElementByLinkText(final String)
           Parameters In : String [ Specific Text ]
           Parameters Out : By [ Locator ]
           Details : API to search for a specific element in the DOM [HTML] using specific text and return By Element
    */
    public By findElementByLinkText(final String text)
    {
        return By.linkText(text);
    }
    /*
           Signature : findElementByPartialLinkText(final String)
           Parameters In : String [ Partial Specific Text ]
           Parameters Out : By [ Locator ]
           Details : API to search for a specific element in the DOM [HTML] using partial specific text and return By Element
    */
    public By findElementByPartialLinkText(final String text)
    {
        return By.partialLinkText(text);
    }
    /*
           Signature : findElementByCssSelector(final String)
           Parameters In : String [ Partial Specific Text ]
           Parameters Out : By [ Locator ]
           Details : API to search for a specific element in the DOM [HTML] using CSS selector and return By Element
    */
    public By findElementByCssSelector(final String selector)
    {
        return By.cssSelector(selector);
    }
    /*
           Signature : findElementByXPath(final String)
           Parameters In : String [ Partial Specific Text ]
           Parameters Out : By [ Locator ]
           Details : API to search for a specific element in the DOM [HTML] using XPATH and return By Element
    */
    public By findElementByXPath(final String path)
    {
        return By.xpath(path);
    }
    /*
           Signature : moveToElementUsingMouse(final By)
           Parameters In : By [ Locator ]
           Parameters Out : Null
           Details : API to move the mouse towards specific element automated without human interference
    */
    public void moveToElementUsingMouse(final By locator)
    {
        action.moveToElement(findElement(locator)).perform();
    }
    /*
           Signature : moveToElementUsingMouse(final By)
           Parameters In : By [ Locator ]
           Parameters Out : Null
           Details : API to move the mouse towards specific element automated without human interference
    */
    public void clickOnElementUsingMouse(final By locator)
    {
        action.moveToElement(findElement(locator)).perform();
        action.click().perform();
    }
    /*
           Signature : dragAndDropBetweenTwoElements(final By , final By)
           Parameters In : By [ Source Locator ]
                           By [ Destination Locator ]
           Parameters Out : Null
           Details : API to drag and drop element from location to another automated without human interference
    */
    public void dragAndDropBetweenTwoElements(final By srcLocator , final By destLocator)
    {
        action.dragAndDrop(findElement(srcLocator),findElement(destLocator)).perform();
    }

    /*
           Signature : pressDoubleClickOnMouse(final By)
           Parameters In : By [ Source Locator ]
           Parameters Out : Null
           Details : API to click twice on the mouse in a specific element automated without human interference
    */
    public void pressDoubleClickOnMouse(final By locator)
    {
        action.doubleClick(findElement(locator)).perform();
    }
    /*
           Signature : pressRightClickOnMouse(final By)
           Parameters In : By [ Source Locator ]
           Parameters Out : Null
           Details : API to right-click on the mouse in a specific element automated without human interference
    */
    public void pressRightClickOnMouse(final By locator)
    {
        action.contextClick(findElement(locator)).perform();
    }
    /*
           Signature : sendKeysUsingAction(final By , final String)
           Parameters In : By [ Source Locator ]
                           String [ Text to be sent ]
           Parameters Out : Null
           Details : API to send text in a specific element automated without human interference
    */
    public void sendKeysUsingAction(final By locator , final String keys)
    {
        action.click(findElement(locator)).sendKeys(keys).perform();
    }
    /*
           Signature : pressOnKeyboardElement(final KeyboardLetters)
           Parameters In : KeyboardLetters [ Keyboard letter to be pressed ]
           Parameters Out : Null
           Details : API to simulate pressing on any button in the pc keyboard automated without human interference
    */
    public void pressOnKeyboardElement(final KeyboardLetters button)
    {
        switch(button)
        {
            case NUMBER_0 -> action.sendKeys(Keys.NUMPAD0).perform();
            case NUMBER_1 -> action.sendKeys(Keys.NUMPAD1).perform();
            case NUMBER_2 -> action.sendKeys(Keys.NUMPAD2).perform();
            case NUMBER_3 -> action.sendKeys(Keys.NUMPAD3).perform();
            case NUMBER_4 -> action.sendKeys(Keys.NUMPAD4).perform();
            case NUMBER_5 -> action.sendKeys(Keys.NUMPAD5).perform();
            case NUMBER_6 -> action.sendKeys(Keys.NUMPAD6).perform();
            case NUMBER_7 -> action.sendKeys(Keys.NUMPAD7).perform();
            case NUMBER_8 -> action.sendKeys(Keys.NUMPAD8).perform();
            case NUMBER_9 -> action.sendKeys(Keys.NUMPAD9).perform();
            case ESC_BUTTON -> action.sendKeys(Keys.ESCAPE).perform();
            case F1_BUTTON -> action.sendKeys(Keys.F1).perform();
            case F2_BUTTON -> action.sendKeys(Keys.F2).perform();
            case F3_BUTTON -> action.sendKeys(Keys.F3).perform();
            case F4_BUTTON -> action.sendKeys(Keys.F4).perform();
            case F5_BUTTON -> action.sendKeys(Keys.F5).perform();
            case F6_BUTTON -> action.sendKeys(Keys.F6).perform();
            case F7_BUTTON -> action.sendKeys(Keys.F7).perform();
            case F8_BUTTON -> action.sendKeys(Keys.F8).perform();
            case F9_BUTTON -> action.sendKeys(Keys.F9).perform();
            case F10_BUTTON -> action.sendKeys(Keys.F10).perform();
            case F11_BUTTON -> action.sendKeys(Keys.F11).perform();
            case F12_BUTTON -> action.sendKeys(Keys.F12).perform();
            case DELETE_BUTTON -> action.sendKeys(Keys.DELETE).perform();
            case BACKSPACE_BUTTON -> action.sendKeys(Keys.BACK_SPACE).perform();
            case ENTER_BUTTON -> action.sendKeys(Keys.ENTER).perform();
            case SHIFT_BUTTON -> action.sendKeys(Keys.SHIFT).perform();
            case ARROW_UP -> action.sendKeys(Keys.ARROW_UP).perform();
            case ARROW_DOWN -> action.sendKeys(Keys.ARROW_DOWN).perform();
            case ARROW_LEFT -> action.sendKeys(Keys.ARROW_LEFT).perform();
            case ARROW_RIGHT -> action.sendKeys(Keys.ARROW_RIGHT).perform();
            case CTRL_BUTTON -> action.sendKeys(Keys.CONTROL).perform();
            case FN_BUTTON -> action.sendKeys(Keys.FN).perform();
            case ALT_BUTTON -> action.sendKeys(Keys.ALT).perform();
        }
    }
    /*
           Signature : scrollToElementUsingMouse(final By)
           Parameters In : By [ Source Locator ]
           Parameters Out : Null
           Details : API to scroll to a specific element automated without human interference
    */
    public void scrollToElementUsingMouse(final By locator)
    {
        action.scrollToElement(findElement(locator)).perform();
    }
    /*
           Signature : switchBetweenTabs(final String)
           Parameters In : String [ Website ID ]
           Parameters Out : Null
           Details : API to switch between tabs
    */
    public void switchBetweenTabs(final String id)
    {
        browser_.switchTo().window(id);
    }
    /*
           Signature : acceptAlarm()
           Parameters In : Null
           Parameters Out : Null
           Details : API to accept alarms that pop up alone
    */
    public void acceptAlarm()
    {
        browser_.switchTo().alert().accept();
    }
    /*
           Signature : rejectOrDismissAlarm()
           Parameters In : Null
           Parameters Out : Null
           Details : API to reject/cancel/decline alarms that pop up alone
    */
    public void rejectOrDismissAlarm()
    {
        browser_.switchTo().alert().dismiss();
    }
    /*
           Signature : sendTextInAlarm(final String)
           Parameters In : String [ Text to be written in alarm ]
           Parameters Out : Null
           Details : API to write text in the alarms that pop up alone
    */
    public void sendTextInAlarm(final String text)
    {
        browser_.switchTo().alert().sendKeys(text);
    }
    /*
           Signature : getTextInAlarm()
           Parameters In : Null
           Parameters Out : String
           Details : API to read/get/return text in the alarms that pop up alone
    */
    public String getTextInAlarm()
    {
        return browser_.switchTo().alert().getText();
    }
    /*
           Signature : switchToIFrame(final By)
           Parameters In : By [ Locator of the Element ]
           Parameters Out : Null
           Details : API to switch to another frame existing in the page
    */
    public void switchToIFrame(final By locator)
    {
        browser_.switchTo().frame(findElement(locator));
    }
    /*
           Signature : switchToSourcePageFromIFrame()
           Parameters In : Null
           Parameters Out : Null
           Details : API to switch to original page that opened first frame
    */
    public void switchToSourcePageFromIFrame()
    {
        browser_.switchTo().defaultContent();
    }
    /*
           Signature : returnOneStepBackFromIFrame()
           Parameters In : Null
           Parameters Out : Null
           Details : API to switch to parent page that opened current frame
    */
    public void returnOneStepBackFromIFrame()
    {
        browser_.switchTo().parentFrame();
    }
    /*
           Signature : takeScreenShotOfBrowser()
           Parameters In : Null
           Parameters Out : File [ Screenshot taken ]
           Details : API to take screenshot of the whole browser
    */
    public File takeScreenShotOfBrowser()
    {
        String timeStamp = new SimpleDateFormat("yyyy_MM_dd_HH:mm:ss").format(new Date());
        File Src = ((TakesScreenshot)browser_).getScreenshotAs(OutputType.FILE);
        File Dest = new File("Screenshot_" + timeStamp + ".png");
        try {
            FileHandler.copy(Src, Dest);
            return Dest;
        } catch (IOException e) {
            throw new RuntimeException("Failed to save screenshot", e);
        }
    }
    /*
           Signature : takeScreenShotOfElement(final By)
           Parameters In : By [ Locator of the Element ]
           Parameters Out : File [ Screenshot taken ]
           Details : API to take screenshot of a specific element
    */
    public File takeScreenShotOfElement(final By locator)
    {
        String timeStamp = new SimpleDateFormat("yyyy_MM_dd_HH:mm:ss").format(new Date());
        File Src = findElement(locator).getScreenshotAs(OutputType.FILE);
        File Dest = new File("Screenshot_" + timeStamp + ".png");
        try {
            FileHandler.copy(Src, Dest);
            return Dest;
        } catch (IOException e) {
            throw new RuntimeException("Failed to save screenshot", e);
        }
    }
}
