package api.test;

import api.endpoint.UserEndPoints;
import api.payload.User;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.apache.logging.log4j.Logger;

public class UserTests {

    Faker faker;
    User userpayLoad;
    public Logger logger;
    @BeforeClass
    public void setupdata(){
        faker = new Faker();
        userpayLoad = new User();

        userpayLoad.setId(faker.idNumber().hashCode());
        userpayLoad.setUsername(faker.name().username());
        userpayLoad.setFirstName(faker.name().firstName());
        userpayLoad.setLastName(faker.name().lastName());
        userpayLoad.setEmail(faker.internet().safeEmailAddress());
        userpayLoad.setPassword(faker.internet().password(0, 10));
        userpayLoad.setPhone(faker.phoneNumber().cellPhone());

        //logs
        logger = LogManager.getLogger(this.getClass());



    }
    @Test(priority = 1)
    public void testPostUser(){

       logger.info("****** Creating User");
       Response response =  UserEndPoints.createUser(userpayLoad);
       response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
        logger.info("********** User is created");
    }


    @Test(priority = 2)
    public void testGetUserByName()  {
       logger.info("******* Getting user info");
       Response response = UserEndPoints.getUser(this.userpayLoad.getUsername());
       response.then().log().all();
       response.statusCode();
       Assert.assertEquals(response.getStatusCode(), 200);
       logger.info("******** User info is displayed");

    }
    @Test(priority = 3)
    public void testupdateUserByName(){

        logger.info("********Updating User");
        //Update data using payload
        userpayLoad.setFirstName(faker.name().firstName());
        userpayLoad.setLastName(faker.name().lastName());
        userpayLoad.setEmail(faker.internet().safeEmailAddress());


        Response response =  UserEndPoints.updateUser(this.userpayLoad.getUsername(), userpayLoad);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);

        //checking data after update

        Response responseAfterUpdate = UserEndPoints.getUser(this.userpayLoad.getUsername());
        responseAfterUpdate.then().log().all();
        responseAfterUpdate.statusCode();
        Assert.assertEquals(responseAfterUpdate.getStatusCode(), 200);
        logger.info("****** User is updated");



    }

    @Test(priority = 4)
    public void testdeleteUserByName(){

        logger.info("********* Deleting User");
        Response response = UserEndPoints.deleteUser(this.userpayLoad.getUsername());
        Assert.assertEquals(response.getStatusCode(), 200);
        logger.info("********** User is deleted");

    }
}
