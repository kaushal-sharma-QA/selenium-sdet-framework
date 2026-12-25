package com.sdet.utils;

public class testDataProvider {

    public static final String valid_user = "student";
    public static final String valid_password = "Password123";
    public static final String invalid_user = "wronguser";
    public static final String invalid_password = "wrongpass";

    public static final String heroku_valid_user = "tomsmith";
    public static final String heroku_valid_password = "SuperSecretPassword!";
    public static final String heroku_invalid_user = "invaliduser";
    public static final String heroku_invalid_password = "invalidpassword";

    public static final String empty_String = "";

    public static Object[][] loginScenario()
    {
        return new Object[][]
                {
                        {valid_user,valid_password,true, "valid Credentials"},
                        {invalid_user,invalid_password,false,"Invalid credentials"},
                        {valid_user,invalid_password,false,"Wrong Password"},
                        {empty_String,valid_password,false,"Please Enter valid User"},
                };

    }

    public static Object[][] herokuLoginScenario()
    {
        return new Object[][]
        {
                {heroku_valid_user,heroku_valid_password,true,"Valid Credentials"},
                {heroku_invalid_user,heroku_invalid_password,false,"invalid Credential"},
                {heroku_valid_user,empty_String,false,"Empty Password"},
                {empty_String,heroku_valid_password,false,"Empty username"},
        };
    }

}
