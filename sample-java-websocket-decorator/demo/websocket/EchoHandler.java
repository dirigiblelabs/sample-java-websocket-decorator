package demo.websocket;

import org.eclipse.dirigible.sdk.net.Websocket;
import org.eclipse.dirigible.sdk.net.WebsocketHandler;

/**
 * Strong-interface websocket style: implement WebsocketHandler and override only the callbacks you
 * need — the rest default to no-ops.
 */
@Websocket(name = "Java Echo", endpoint = "java-echo")
public class EchoHandler implements WebsocketHandler {

    @Override
    public void onOpen() {
        System.out.println("EchoHandler: client connected");
    }

    @Override
    public void onMessage(String message, String from) {
        System.out.println("EchoHandler (" + from + "): " + message);
    }
}
