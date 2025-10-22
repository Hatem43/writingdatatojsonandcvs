import com.helger.commons.csv.CSVWriter;
import com.shaft.driver.SHAFT;
import org.json.JSONException;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.io.FileWriter;
import java.io.IOException;


public class csvinpudata extends LoginPage {



    By suppliername= By.xpath("//label[normalize-space()='Supplier Name']");
    By suppliertype=By.xpath("//th[normalize-space()='Type']");
    By status=By.xpath("//th[normalize-space()='Status']");

    public csvinpudata(SHAFT.GUI.WebDriver driver) {
        super(driver);
    }


    public void writeDataToCSV(String suppname, String supptype, String suppstatus) throws IOException, ParseException, JSONException {


        FileWriter CSVFile=new FileWriter("src/test/resources/testDataFiles/suppliereeinfo.csv");
        CSVWriter csv=new CSVWriter(CSVFile);

        WebElement suppliernam=driver.getDriver().findElement(suppliername);
        String suppliername=suppliernam.getText();
        WebElement suppliertyp=driver.getDriver().findElement(suppliertype);
        String suppliertype=suppliertyp.getText();
        WebElement supplierstats=driver.getDriver().findElement(status);
        String supplierstatus=supplierstats.getText();

        csv.writeNext(suppliername,suppliertype,supplierstatus);
        csv.writeNext(suppname,supptype,suppstatus);

        csv.close();


    }

}
