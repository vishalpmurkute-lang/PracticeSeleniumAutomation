package framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ElementsPage {
    private WebDriver driver;
    private By fullName = By.id("userName");
    private By email = By.id("userEmail");
    private By address = By.id("currentAddress");
    private By submit = By.id("submit");

    public ElementsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openTextBox() {
        driver.get("https://demoqa.com/text-box");
    }

    public void fillForm(String name, String mail, String addr) {
        driver.findElement(fullName).sendKeys(name);
        driver.findElement(email).sendKeys(mail);
        driver.findElement(address).sendKeys(addr);
        driver.findElement(submit).click();
    }

    public boolean isSubmitted() {
        return driver.findElements(By.id("name")).size() > 0;
    }
}
