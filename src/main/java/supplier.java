import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;


public class supplier extends LoginPage{



    By supplierSearchTable = By.xpath("//div[@class='table-area']");




    public supplier(SHAFT.GUI.WebDriver driver) {
        super(driver);
    }




    public String getsuppliername(String supplierNam_input) {

        String actualSupplierName = "";
        boolean isFound = false;

        while(true) {
            List<WebElement> suppliers = driver.getDriver().findElements(supplierSearchTable);

            for (WebElement supp : suppliers) {

                    WebElement suppElement = supp.findElement(By.xpath("//td[normalize-space()='" + supplierNam_input + "']"));
                actualSupplierName = suppElement.getText();

                if (actualSupplierName.equalsIgnoreCase(supplierNam_input)) {
                    isFound = true;
                    break;

                }

                else {
                    System.out.println("the supplier "+ supplierNam_input + "not exist");
                }

            }

                if (isFound) {
                    break;
                }
        }
        return actualSupplierName;
    }



    public String getSupplierType(String supplierType_input) {


        String actualsupplierType = "";
        boolean isFound = false;

        while(true) {
            List<WebElement> suppliers = driver.getDriver().findElements(supplierSearchTable);

            for (WebElement supp : suppliers) {

                    WebElement suppElement = supp.findElement(By.xpath("//td[text()='" + supplierType_input + "']"));
                actualsupplierType = suppElement.getText();

                if (actualsupplierType.equalsIgnoreCase(supplierType_input)) {
                    isFound = true;
                    break;

                }

                else {
                    System.out.println("the supplier type "+ supplierType_input + "not exist");
                }

            }

            if (isFound) {
                break;
            }
        }
        return actualsupplierType;
    }


    public String getsupplierstatus(String supplierstatus_input) {


        String actualSupplierStatus = "";
        boolean isFound = false;

        while(true) {
            List<WebElement> suppliers = driver.getDriver().findElements(supplierSearchTable);

            for (WebElement supp : suppliers) {

                WebElement suppElement = supp.findElement(By.xpath("//td[text()='" + supplierstatus_input + "']"));
                actualSupplierStatus = suppElement.getText();
                if (actualSupplierStatus.equalsIgnoreCase(supplierstatus_input)) {
                    isFound = true;
                    break;

                }

                else {
                    System.out.println("the supplier status "+ supplierstatus_input + "not exist");
                }
            }

            if (isFound) {
                break;
            }
        }
        return actualSupplierStatus;
    }


}
