package core;

import models.HttpRequest;
import models.HttpResponse;

import java.util.List;

public class Chain {
    List<Middleware> middlewareList;
    int index = 0;
    Router router;

    public Chain(List<Middleware> middlewareList, Router router) {
        this.middlewareList = middlewareList;
        this.router = router;
    }

    void next(HttpRequest request, HttpResponse response){
        if(index < middlewareList.size()){
            Middleware current = middlewareList.get(index);
            index++;
            current.handle(request, response, this);
        }
        else{
            router.route(request, response);
        }
    }
}
