package core;

import models.HttpRequest;

import java.util.HashMap;
import java.util.Map;
import models.HttpResponse;
import models.HttpRequest;

public class Router {
    Map<String, Map<String, Handler>> routes;

    public Router(){
        this.routes = new HashMap<>();
    }

    public void addRoute(String method, String path, Handler handler){
        // 1. Check if path exists in routes map. If not, create a new inner HashMap for that path
        Map<String, Handler> methodMap = routes.computeIfAbsent(path, k -> new HashMap<>());

        // 2. Put the handler in the inner map with method as key
        methodMap.put(method, handler);
    }

    public HttpResponse route(HttpRequest request){
        String path = request.getPath();
        String method = request.getMethod();

        HttpResponse response = new HttpResponse();
        if(routes.containsKey(path) && routes.get(path).containsKey(method)){
            Handler handler = routes.get(path).get(method);
            handler.handle(request, response);
        }
        else{
            response.setStatusCode(404);
            response.setStatusMessage("Not Found");
        }

        return response;

    }
}
