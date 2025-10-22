import com.shaft.driver.SHAFT;
import org.json.JSONException;
import org.json.simple.parser.ParseException;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.io.FileWriter;
import java.io.IOException;

public class jsoninputdata extends LoginPage{




    By suppliername= By.xpath("//label[normalize-space()='Supplier Name']");
    By suppliertype=By.xpath("//th[normalize-space()='Type']");
    By status=By.xpath("//th[normalize-space()='Status']");

    public jsoninputdata(SHAFT.GUI.WebDriver driver) {
        super(driver);
    }


    public void writeDataToJson(String suppname, String supptype, String suppstatus) throws IOException, ParseException, JSONException {


      JSONObject jsonObj = new JSONObject();


        WebElement suppliernam=driver.getDriver().findElement(suppliername);
        String suppliername=suppliernam.getText();
        WebElement suppliertyp=driver.getDriver().findElement(suppliertype);
        String suppliertype=suppliertyp.getText();
        WebElement supplierstats=driver.getDriver().findElement(status);
        String supplierstatus=supplierstats.getText();

        jsonObj.put(suppliername, suppname);
        jsonObj.put(suppliertype, supptype);
        jsonObj.put(supplierstatus, suppstatus);

      FileWriter JsonFile=new FileWriter("src/test/resources/testDataFiles/supplierinfo.json");

        JsonFile.write(jsonObj.toJSONString());
        JsonFile.close();


    }

}
