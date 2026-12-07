package io.github.mkassel.webhookrelay.api;

import java.util.Map;

public record EventRequest(
    String type,
    Map<String, Object> payload) {
}
