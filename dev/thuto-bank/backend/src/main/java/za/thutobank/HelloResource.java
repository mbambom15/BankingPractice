package za.thutobank;
// first endpoint when someone visits the URL api

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

//this is like app.route in flask apps
@Path("/hello")
public class HelloResource {
    @GET
    public String hello(){
        return "thuto bank is running!";
    }
}
