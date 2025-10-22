import org.json.JSONException;
import org.json.simple.parser.ParseException;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.IOException;

public class supplierTC extends TCbase {

    DashboardPage Dashboard;
    LoginPageTC login;
    supplier suppers;
    jsoninputdata jsoninfo;
    csvinpudata csvinfo;


    @BeforeTest
    public void setup() throws InterruptedException {
        login=new LoginPageTC();
        login.loginWithValidCredentials();
        Dashboard = new DashboardPage(driver);
        Dashboard.openMaster();
        Dashboard.openMaster_Supplier();
        Dashboard.opensupplierpage();
        suppers=new supplier(driver);
        jsoninfo=new jsoninputdata(driver);
        csvinfo=new csvinpudata(driver);

    }


  @Test
    public void testsupplierdata() throws IOException, ParseException, JSONException {

      String suppname=suppers.getsuppliername("Amadeus");
      String supptype=suppers.getSupplierType("GDS");
      String suppstatus=suppers.getsupplierstatus("Approved");

      jsoninfo.writeDataToJson(suppname,supptype, suppstatus);
      csvinfo.writeDataToCSV(suppname,supptype, suppstatus);


  }


}
