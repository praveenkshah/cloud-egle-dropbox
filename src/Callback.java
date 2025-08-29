import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

class DropboxOAuthCallbackServer {

    public static void main(String[] args) throws IOException {
        // Start HTTP server on port 8080
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // Handle /callback route
        server.createContext("/callback", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                // Parse query parameters
                String query = exchange.getRequestURI().getQuery();
                String responseMessage;

                if (query != null && query.contains("code=")) {
                    String code = query.split("code=")[1].split("&")[0];
                    responseMessage = "Authorization code received: " + code +
                            "\n\nNow exchange this code for an access token.";
                    System.out.println("Authorization Code: " + code);
                } else {
                    responseMessage = "No authorization code found in the callback URL.";
                }

                // Send response to browser
                exchange.sendResponseHeaders(200, responseMessage.getBytes().length);
                OutputStream os = exchange.getResponseBody();
                os.write(responseMessage.getBytes());
                os.close();
            }
        });

        server.setExecutor(null);
        server.start();
        System.out.println("OAuth Callback server running on http://localhost:8080/callback");
    }
}
