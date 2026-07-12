package core;

import models.HttpRequest;
import models.HttpResponse;
import java.time.LocalDateTime;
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

        LocalDateTime currentDateTime = LocalDateTime.now();
        String timestamp =  currentDateTime.toString();
        System.out.println(timestamp + " | " + method + " " + path + " → " + status + " (" + timeTaken + " ms)");
    }
}

