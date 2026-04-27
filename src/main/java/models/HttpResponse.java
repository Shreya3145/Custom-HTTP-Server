package models;

import lombok.Data;
import utils.JsonUtil;

import java.util.HashMap;
import java.util.Map;

@Data
public class HttpResponse {

    private int statusCode;
    private String statusMessage;
    private Map<String, String> headers = new HashMap<>();
    private String body;

    public void json(Object obj) {
        String json = JsonUtil.stringify(obj);
        this.setBody(json);
        this.getHeaders().put("Content-Type", "application/json");
    }
}
