package com.test.rest.javapapers.webservices.rest.jersey;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/helloworld")
public class HelloWorldResource {

  @GET
  @Produces(MediaType.TEXT_PLAIN)
  public String sayPlainTextHello() {
    return "Hello World RESTful Jersey!";
  }

  @GET
  @Produces(MediaType.TEXT_XML)
  public String sayXmlHello() {
    return "<?xml version=\"1.0\"?><hello>Hello World RESTful Jersey!</hello>";
  }

  @GET
  @Produces(MediaType.TEXT_HTML)
  public String sayHtmlHello() {
    return "<!DOCTYPE html><html><head><title>Hello World RESTful Jersey</title></head>"
        + "<body><h1>Hello World RESTful Jersey!</h1></body></html>";
  }
}
