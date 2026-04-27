package core;

import models.HttpRequest;
import models.HttpResponse;

@FunctionalInterface
public interface Handler {
    void handle(HttpRequest request, HttpResponse response);
}
