package core;

import models.HttpRequest;
import utils.JsonUtil;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class RequestParser {

    public static HttpRequest parse(InputStream in) throws IOException {
        // 1. Read request line (GET /users HTTP/1.1)
        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
        String requestLine = reader.readLine();
        HashMap<String, String> headers = new HashMap<>();


        if (requestLine == null) {
            throw new IOException("Empty request");
        }

        String[] parts = requestLine.split(" ");
        if (parts.length != 3) {
            throw new IOException("Invalid request line");
        }
        String method = parts[0];
        String fullPath = parts[1];
        String path = fullPath.contains("?") ? fullPath.substring(0,fullPath.indexOf("?")) : fullPath;
        String queryParams = fullPath.contains("?") ? fullPath.substring(fullPath.indexOf("?") + 1) : "";
        String version = parts[2];

        Map<String, String> queryParamsMap = new HashMap<>();
        if (!queryParams.isEmpty()) {
            String[] pairs = queryParams.split("&");
            for (String pair : pairs) {
                String[] kv = pair.split("=");
                if (kv.length == 2) {
                    queryParamsMap.put(kv[0], kv[1]);
                }
            }
        }


        // 2. Parse method, path, version
        HttpRequest request = new HttpRequest();
        request.setMethod(method);
        request.setPath(path);
        request.setQueryParams(queryParamsMap);
        request.setVersion(version);
        request.setHeaders(headers);





        // 3. Read headers until empty line
        String headerLine;
        while ((headerLine = reader.readLine()) != null && !headerLine.isEmpty()) {
            String[] headerParts = headerLine.split(":", 2);
            headers.put(headerParts[0], headerParts[1].trim());
        }

        // 4. If Content-Length exists, read body
        String contentLengthHeader = headers.get("Content-Length");
        if (contentLengthHeader != null) {
            int contentLength = Integer.parseInt(contentLengthHeader);

            char[] array = new char[contentLength];
            int totalRead = 0;

            while(totalRead < contentLength){
                int bytesRead = reader.read(array, totalRead, contentLength - totalRead);
                if (bytesRead == -1) break;
                totalRead += bytesRead;
            }
            String body = new String(array, 0, totalRead);
            request.setBody(body);

            //5. Adding JSON parsing
            String contentType = headers.get("Content-Type");

            if (contentType != null && contentType.contains("application/json")) {
                request.setJsonBody(JsonUtil.parse(body));
            }
        }



        // 6. Return models.HttpRequest

        return request; // placeholder
    }

}