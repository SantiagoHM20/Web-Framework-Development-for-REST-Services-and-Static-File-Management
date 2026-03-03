package edu.yourname.framework;

import static edu.yourname.framework.WebFramework.get;
import static edu.yourname.framework.WebFramework.staticfiles;

public class App {

    public static void main(String[] args) {
        staticfiles("/webroot");

        get("/hello", (req, res) -> "Hello " + req.getValues("name"));

        get("/pi", (req, res) -> String.valueOf(Math.PI));
    }
}
