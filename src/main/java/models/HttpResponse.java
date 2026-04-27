package models;

import lombok.Data;

import java.util.Map;

@Data
public class HttpResponse {

    private int statusCode;
    private String statusMessage;
    private Map<String, String> headers;
    private String body;

}
