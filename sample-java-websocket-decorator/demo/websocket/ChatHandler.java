package demo.websocket;

import org.eclipse.dirigible.sdk.component.Component;
import org.eclipse.dirigible.sdk.net.WebsocketHandler;

/**
 * Strong-interface websocket style: a {@code @Component} that implements {@link WebsocketHandler}
 * and supplies its own endpoint — no {@code @Websocket} annotation. Clients connect via
 * {@code ws://<host>/websockets/stomp/java-chat}. Override only the callbacks you need; the rest
 * inherit the no-op default.
 */
@Component
public class ChatHandler implements WebsocketHandler {

    static final String ENDPOINT = "java-chat";

    @Override
    public String endpoint() {
        return ENDPOINT;
    }

    @Override
    public void onOpen() {
        System.out.println("ChatHandler: client connected");
    }

    @Override
    public void onMessage(String message, String from) {
        System.out.println("ChatHandler: " + from + " says: " + message);
    }

    @Override
    public void onError(String error) {
        System.out.println("ChatHandler: error: " + error);
    }

    @Override
    public void onClose() {
        System.out.println("ChatHandler: client disconnected");
    }
}
