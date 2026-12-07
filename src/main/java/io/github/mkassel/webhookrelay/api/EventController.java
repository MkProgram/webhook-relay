package io.github.mkassel.webhookrelay.api;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EventController {

  @PostMapping("/api/events")
  public EventRequest receiveEvent(@RequestBody EventRequest request) {
    return request;
  }
}
