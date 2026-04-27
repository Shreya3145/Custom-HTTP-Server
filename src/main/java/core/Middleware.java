package core;
import models.HttpRequest;
import models.HttpResponse;

public interface Middleware {
    void handle(HttpRequest req, HttpResponse res, Chain next);
}
