package edu.yourname.framework;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

public class HttpServer {

    private final Router router;
    private final StaticFileHandler staticFileHandler;
    private final int port;

    public HttpServer(Router router, StaticFileHandler staticFileHandler, int port) {
        this.router = router;
        this.staticFileHandler = staticFileHandler;
        this.port = port;
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("HTTP server listening on port " + port);
            while (true) {
                try (Socket clientSocket = serverSocket.accept()) {
                    handleClient(clientSocket);
                } catch (Exception e) {
                    System.err.println("Request error: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not listen on port: " + port, e);
        }
    }

    private void handleClient(Socket clientSocket) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream(), StandardCharsets.UTF_8));
        OutputStream out = clientSocket.getOutputStream();

        String requestLine = in.readLine();
        if (requestLine == null || requestLine.isBlank()) {
            writeHttpResponse(out, 400, "text/plain; charset=UTF-8", "Bad Request".getBytes(StandardCharsets.UTF_8));
            return;
        }

        String line;
        while ((line = in.readLine()) != null && !line.isEmpty()) {
            // Consume headers for now. This keeps parser correct and extensible.
        }

        Request req = Request.fromRequestLine(requestLine);

        Optional<RouteHandler> routeHandler = router.resolveGet(req.getPath());
        if (routeHandler.isPresent()) {
            Response response = new Response();
            String body;
            try {
                body = routeHandler.get().handle(req, response);
            } catch (Exception e) {
                response.setStatusCode(500);
                response.setContentType("text/plain; charset=UTF-8");
                body = "Internal Server Error";
            }
            byte[] content = (body == null ? "" : body).getBytes(StandardCharsets.UTF_8);
            writeHttpResponse(out, response.getStatusCode(), response.getContentType(), content);
            return;
        }

        Optional<StaticFileHandler.StaticResource> staticResource = staticFileHandler.resolve(req.getPath());
        if (staticResource.isPresent()) {
            StaticFileHandler.StaticResource resource = staticResource.get();
            writeHttpResponse(out, 200, resource.getMimeType(), resource.getContent());
            return;
        }

        writeHttpResponse(out, 404, "text/plain; charset=UTF-8", "404 Not Found".getBytes(StandardCharsets.UTF_8));
    }

    private void writeHttpResponse(OutputStream out, int statusCode, String contentType, byte[] body) throws IOException {
        String statusLine = "HTTP/1.1 " + statusCode + " " + Response.reasonPhrase(statusCode) + "\r\n";
        String headers = "Content-Type: " + contentType + "\r\n"
                + "Content-Length: " + body.length + "\r\n"
                + "Connection: close\r\n\r\n";

        out.write(statusLine.getBytes(StandardCharsets.UTF_8));
        out.write(headers.getBytes(StandardCharsets.UTF_8));
        out.write(body);
        out.flush();
    }
}
