package api.endpoint;




//Swagger Ui : https://petstore.swagger.io/

//create user(post): https://petstore.swagger.io/user

// get user(login): https://petstore.swagger.io/user/{username}

// update user(Put): https://petstore.swagger.io/user/{username}

// delete user(delete): https://petstore.swagger.io/user/{username}

public class Routes {
    public static String base_url = "https://petstore.swagger.io/v2";


    //User

    public static String post_url = "https://petstore.swagger.io/v2/user";

    public static String get_url = base_url + "/user/{username}";

    public static String update_url = base_url + "/user/{username}";

    public static String delete_url = base_url + "/user/{username}";


    //Store

    //here we will store the store module urls


    //pet

    //pet model urls we will store here
}
