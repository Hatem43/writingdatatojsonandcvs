import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;

public class DashboardPage extends LoginPage {



    public DashboardPage(SHAFT.GUI.WebDriver driver) {

        super(driver);
    }


    By Master = By.xpath("//a[normalize-space()='Master']");

    By Supplier = By.xpath("//li[2]//tilde-theme-accordion[1]//header[1]//a[1]");





    public void openMaster() {
        driver.element().click(Master);
    }

    public void opensupplierpage() {
        driver.element().click(By.xpath("//a[@href='/master/supplier/supplier']//span[contains(text(),'Supplier')]"));
    }



    public void openMaster_Supplier() {
        driver.element().click(Supplier);
    }
    

}
