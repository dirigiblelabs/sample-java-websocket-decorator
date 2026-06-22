package demo.websocket;

import org.eclipse.dirigible.sdk.net.OnClose;
import org.eclipse.dirigible.sdk.net.OnMessage;
import org.eclipse.dirigible.sdk.net.OnOpen;
import org.eclipse.dirigible.sdk.net.Websocket;

/**
 * Method-level callback style (Jakarta-WebSocket flavour): annotate methods with @OnOpen / @OnMessage /
 * @OnClose. A non-void @OnMessage return value is sent back to the client.
 */
@Websocket(name = "Java Ticker", endpoint = "java-ticker")
public class TickerHandler {

    @OnOpen
    public void opened() {
        System.out.println("TickerHandler: client connected");
    }

    @OnMessage
    public String message(String message, String from) {
        return "tick: " + message;
    }

    @OnClose
    public void closed() {
        System.out.println("TickerHandler: client disconnected");
    }
}
