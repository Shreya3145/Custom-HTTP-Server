import core.HttpServer;
import core.Router;

import java.io.IOException;
import java.util.Map;

public class Driver {
    public static void main(String[] args) throws IOException {
        Router router = new Router();

//        router.addRoute("GET", "/", (request, response) -> {
//            response.setStatusCode(200);
//            response.setStatusMessage("OK");
//            response.getHeaders().put("Content-Type", "text/plain");
//            response.setBody("Connection Successful");
//        });

        router.addRoute("POST", "/user", (req, res) -> {
            Map<String, Object> body = req.getJsonBody();

            String name = (String) body.get("name");

            res.setStatusCode(200);
            res.setStatusMessage("OK");

            res.json(Map.of(
                    "message", "User created",
                    "name", name
            ));
        });

        router.addRoute("GET", "/users", (req, res) -> {
            Map<String, String> params = req.getQueryParams();
            System.out.println(params);  // Should print {id=123, name=john}
            res.setStatusCode(200);
            res.setBody("Got params: " + params);
        });

        HttpServer server = new HttpServer(router);
        server.run();
    }
}
