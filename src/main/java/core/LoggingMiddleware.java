package core;

import models.HttpRequest;
import models.HttpResponse;

public class LoggingMiddleware implements Middleware{

    @Override
    public void handle(HttpRequest req, HttpResponse res, Chain next) {
        long start = System.currentTimeMillis();

        String method = req.getMethod();
        String path = req.getPath();

        next.next(req, res);

        long end = System.currentTimeMillis();

        int status = res.getStatusCode();
        long timeTaken = end - start;

        System.out.println(method + " " + path + " → " + status + " (" + timeTaken + " ms)");
    }
}

