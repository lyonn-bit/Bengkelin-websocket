import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;

import java.net.InetSocketAddress;
import java.util.regex.Pattern;

public class App {
    private static final Pattern ALLOWED_EVENT = Pattern.compile(
            "\"event\"\\s*:\\s*\"(product\\.changed|users\\.changed|service\\.changed|transaction\\.changed|pelanggan\\.changed|kendaraan\\.changed)\""
    );

    public static void main(String[] args) throws Exception {
        String configuredHost = System.getenv("BENGKELIN_WS_HOST");
        String host = configuredHost == null || configuredHost.isBlank() ? "127.0.0.1" : configuredHost;
        final String bindHost = host;
        String configuredPort = System.getenv("BENGKELIN_WS_PORT");
        int port = configuredPort == null || configuredPort.isBlank() ? 8080 : Integer.parseInt(configuredPort);

        WebSocketServer server = new WebSocketServer(new InetSocketAddress(bindHost, port)) {
            @Override
            public void onOpen(WebSocket connection, ClientHandshake handshake) {
                System.out.println("Client terhubung. Total: " + getConnections().size());
            }

            @Override
            public void onClose(WebSocket connection, int code, String reason, boolean remote) {
                System.out.println("Client terputus. Total: " + getConnections().size());
            }

            @Override
            public void onMessage(WebSocket connection, String message) {
                if (message.length() > 4096 || !ALLOWED_EVENT.matcher(message).find()) {
                    connection.close(1008, "Event tidak didukung.");
                    return;
                }
                for (WebSocket client : getConnections()) {
                    if (client.isOpen()) {
                        client.send(message);
                    }
                }
            }

            @Override
            public void onError(WebSocket connection, Exception exception) {
                System.err.println("Kesalahan WebSocket: " + exception.getMessage());
            }

            @Override
            public void onStart() {
                System.out.println("Bengkelin WebSocket aktif di ws://" + bindHost + ":" + port);
            }
        };
        server.start();
    }
}
