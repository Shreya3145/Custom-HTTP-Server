package core;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HttpServer {
    public final int PORT = 8080;
    ServerSocket serverSocket;
    ExecutorService threadPool;
    Router router;
    boolean isRunning;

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
                System.out.println("Client connected");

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
            // 1. Get input/output streams from socket
            InputStream in = socket.getInputStream();
            OutputStream out = socket.getOutputStream();
            // 2. Parse request using core.RequestParser

            // 3. Route request using core.Router
            // 4. Build response using core.ResponseBuilder
            // 5. Write response to socket
            // 6. Close socket
        } catch (Exception e) {
            e.printStackTrace();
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
}
