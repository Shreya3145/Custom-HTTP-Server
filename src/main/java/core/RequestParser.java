package core;

import models.HttpRequest;

import java.io.*;
import java.util.HashMap;

public class RequestParser {

    public static HttpRequest parse(InputStream in) throws IOException {
        // 1. Read request line (GET /users HTTP/1.1)
        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
        String requestLine = reader.readLine();
        HashMap<String, String> headers = new HashMap<>();

        String[] parts = requestLine.split(" ");
        String method = parts[0];
        String path = parts[1];
        String version = parts[2];

        // 2. Parse method, path, version
        HttpRequest request = new HttpRequest();
        request.setMethod(method);
        request.setPath(path);
        request.setVersion(version);
        request.setHeaders(headers);


        // 3. Read headers until empty line
        String headerLine;
        while ((headerLine = reader.readLine()) != null && !headerLine.isEmpty()) {
            String[] headerParts = headerLine.split(":");
            headers.put(headerParts[0], headerParts[1].trim());
        }

        // 4. If Content-Length exists, read body
        String contentLengthHeader = headers.get("Content-Length");
        if (contentLengthHeader != null) {
            int contentLength = Integer.parseInt(contentLengthHeader);
            char[] array = new char[contentLength];
            reader.read(array);
            String body = new String(array);
            request.setBody(body);
        }

        // 5. Return models.HttpRequest

        return request; // placeholder
    }

}