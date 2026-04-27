import core.HttpServer;
import core.Router;

import java.io.IOException;

public class Driver {
    public static void main(String[] args) throws IOException {
        Router router = new Router();

        router.addRoute("GET", "/", (request, response) -> {
            response.setStatusCode(200);
            response.setStatusMessage("OK");
            response.getHeaders().put("Content-Type", "text/plain");
            response.setBody("Hello World");
        });

        HttpServer server = new HttpServer(router);
        server.run();
    }
}
