package hello;

import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

public class GreetingWebClient {
  private WebClient client = WebClient.create("http://localhost:8080");

  private Mono<String> result = client.get()
      .uri("/hello")
      .accept(MediaType.TEXT_PLAIN)
      .exchangeToMono(response -> response.bodyToMono(String.class));

  public String getResult() {
    return ">> result = " + result.block();
  }
}