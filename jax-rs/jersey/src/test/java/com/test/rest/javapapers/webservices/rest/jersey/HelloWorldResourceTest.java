package com.test.rest.javapapers.webservices.rest.jersey;

import static org.junit.Assert.assertEquals;

import javax.ws.rs.core.Application;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.Test;

public class HelloWorldResourceTest extends JerseyTest {

  @Override
  protected Application configure() {
    return new ResourceConfig(HelloWorldResource.class);
  }

  @Test
  public void getHelloWorldReturnsPlainText() {
    Response response = target("helloworld").request(MediaType.TEXT_PLAIN).get();
    try {
      assertEquals(MediaType.TEXT_PLAIN_TYPE, response.getMediaType());
      assertEquals("Hello World RESTful Jersey!", response.readEntity(String.class));
    } finally {
      response.close();
    }
  }

  @Test
  public void getHelloWorldReturnsXml() {
    Response response = target("helloworld").request(MediaType.TEXT_XML).get();
    try {
      assertEquals(MediaType.TEXT_XML_TYPE, response.getMediaType());
      assertEquals(
          "<?xml version=\"1.0\"?><hello>Hello World RESTful Jersey!</hello>",
          response.readEntity(String.class));
    } finally {
      response.close();
    }
  }

  @Test
  public void getHelloWorldReturnsHtml() {
    Response response = target("helloworld").request(MediaType.TEXT_HTML).get();
    try {
      assertEquals(MediaType.TEXT_HTML_TYPE, response.getMediaType());
      assertEquals(
          "<!DOCTYPE html><html><head><title>Hello World RESTful Jersey</title></head>"
              + "<body><h1>Hello World RESTful Jersey!</h1></body></html>",
          response.readEntity(String.class));
    } finally {
      response.close();
    }
  }
}
