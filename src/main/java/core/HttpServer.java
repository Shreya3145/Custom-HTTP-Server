package core;

import models.HttpRequest;
import models.HttpResponse;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HttpServer {
    public final int PORT = 8080;
    ServerSocket serverSocket;
    ExecutorService threadPool;
    Router router;
    boolean isRunning;
    List<Middleware> middlewareList = List.of(new LoggingMiddleware());


    public HttpServer(Router router){
        this.router = router;
        this.isRunning = true;

    }

    public void run()  throws IOException {
        try{
            start();
        }
        catch(IOException e){
            System.out.println("Cannot Start: " + e.getMessage());
            e.printStackTrace();
        }

    }

    private void start() throws IOException {
        try{
            serverSocket = new ServerSocket(PORT);
            System.out.println("Server listening");

            threadPool = Executors.newFixedThreadPool(10);

            while(isRunning){
                Socket socket = serverSocket.accept();
                System.out.println("[INFO] Client connected" + socket.getInetAddress());

                threadPool.submit(() -> handleClient(socket));
            }

        }
        catch (IOException e) {
            System.out.println("Exception: " + e.getMessage());
            e.printStackTrace();
        }

    }

    private void handleClient(Socket socket) {
        try {
            //0. Setting timeout to reduce load
            socket.setSoTimeout(5000);
            // 1. Get input/output streams from socket
            InputStream in = socket.getInputStream();
            OutputStream out = socket.getOutputStream();

            while (true) {
                // 2. Parse request using core.RequestParser
                HttpRequest request;

                try {
                    request = RequestParser.parse(in);
                    if (request == null) break; // client disconnected
                } catch (IOException e) {
                    break; // invalid or timeout → close connection
                }

                // 3. Route request using core.Router
                HttpResponse response;
                try {
                    response = new HttpResponse();
                    Chain chain = new Chain(middlewareList, router);
                    chain.next(request, response);
                } catch (Exception e) {
                    response = new HttpResponse();
                    response.setStatusCode(500);
                    response.setStatusMessage("Internal Server Error");
                    response.getHeaders().putIfAbsent("Content-Type", "text/plain");
                    response.setBody("Internal Server Error");
                }
                /* Enhancement: Adding a connection for multiple request and responses */
                String connection = request.getHeaders().get("Connection");
                boolean shouldClose = (connection != null && connection.equalsIgnoreCase("close"));
                if (shouldClose) {
                    response.getHeaders().put("Connection", "close");
                } else {
                    response.getHeaders().put("Connection", "keep-alive");
                }

                // 4. Build response using core.ResponseBuilder
                byte[] responseBytes = ResponseBuilder.build(response);

                // 5. Write response to socket
                out.write(responseBytes);
                out.flush();

                if(shouldClose) {
                    break;
                }

            }
        }
        catch (IOException e) {
            sendError(socket, 400, "Bad Request");
        }
            finally{
                try {
                    // 6. Close socket
                    socket.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
    }

    private void stop(){
        isRunning = false;
        threadPool.shutdown();

        try {
            serverSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private void sendError(Socket socket, int code, String message) {
        try {
            OutputStream out = socket.getOutputStream();

            HttpResponse response = new HttpResponse();
            response.setStatusCode(code);
            response.setStatusMessage(message);
            response.getHeaders().putIfAbsent("Content-Type", "text/plain");
            response.setBody(message);

            byte[] bytes = ResponseBuilder.build(response);
            out.write(bytes);
            out.flush();

        } catch (IOException ignored) {}
    }
}
