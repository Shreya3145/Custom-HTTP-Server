package models;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class HttpRequest {

    private Map<String, String> headers;
    private String body;
    private String method;
    private String path;
    private Map<String, String> queryParams;
    private String version;
    Map<String, Object> jsonBody;

}
