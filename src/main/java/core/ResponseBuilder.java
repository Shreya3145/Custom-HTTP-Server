package core;

import models.HttpResponse;

public class ResponseBuilder {
    public static byte[] build(HttpResponse response) {
        // 1. Build status line (HTTP/1.1 200 OK)
        int statusCode = response.getStatusCode();
        String statusMessage = response.getStatusMessage();
        String statusLine = "HTTP/1.1 " + statusCode + " " + statusMessage + "\r\n";

        // 2. Build headers
        String header = "";
        for(String key : response.getHeaders().keySet()){
            header += key + ": " + response.getHeaders().get(key) + "\r\n";
        }

        // 3. Add body
        String body = response.getBody();

        String fullResponse = statusLine + header + "\r\n" + body;
        // 4. Convert to bytes and return
        return fullResponse.getBytes();
    }
}
