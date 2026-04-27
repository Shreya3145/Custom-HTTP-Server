package core;

import models.HttpResponse;

import java.nio.charset.StandardCharsets;
import java.util.Map;

public class ResponseBuilder {
    public static byte[] build(HttpResponse response) {

        // 1. Body to bytes
        String body = response.getBody();
        if (body == null) {
            body = "";
        }
        byte[] bodyBytes = body.getBytes(StandardCharsets.UTF_8);

        // 2. Required headers
        response.getHeaders().put("Content-Length", String.valueOf(bodyBytes.length));
        response.getHeaders().putIfAbsent("Content-Type", "text/plain");

        // 3. Build status line
        StringBuilder sb = new StringBuilder();
        sb.append("HTTP/1.1 ")
                .append(response.getStatusCode())
                .append(" ")
                .append(response.getStatusMessage())
                .append("\r\n");

        // 4. Build headers
        for (Map.Entry<String, String> entry : response.getHeaders().entrySet()) {
            sb.append(entry.getKey())
                    .append(": ")
                    .append(entry.getValue())
                    .append("\r\n");
        }

        // 5. Blank line (end of headers)
        sb.append("\r\n");

        // 6. Convert headers → bytes
        byte[] headerBytes = sb.toString().getBytes(StandardCharsets.UTF_8);

        // 7. Combine header + body
        byte[] finalBytes = new byte[headerBytes.length + bodyBytes.length];

        System.arraycopy(headerBytes, 0, finalBytes, 0, headerBytes.length);
        System.arraycopy(bodyBytes, 0, finalBytes, headerBytes.length, bodyBytes.length);

        return finalBytes;
    }
}