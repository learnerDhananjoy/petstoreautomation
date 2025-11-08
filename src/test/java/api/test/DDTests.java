package api.test;

import api.endpoint.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DDTests {


    @Test(priority = 1, dataProvider = "Data", dataProviderClass = DataProviders.class)
    public void testpostuser(String UserID, String UserName, String FirstName, String LastName, String Email, String Password, String Phone ){
        User userpayload = new User();

        userpayload.setId(Integer.parseInt(UserID));
        userpayload.setUsername(UserName);
        userpayload.setFirstName(FirstName);
        userpayload.setLastName(LastName);
        userpayload.setEmail(Email);
        userpayload.setPassword(Password);
        userpayload.setPhone(Phone);

        Response response =  UserEndPoints.createUser(userpayload);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);



    }


    @Test(priority = 2, dataProvider = "UserNames", dataProviderClass = DataProviders.class)
    public void testdeleteUserByName(String userName){

        Response response =  UserEndPoints.deleteUser(userName);
        Assert.assertEquals(response.getStatusCode(), 200);

    }
}
