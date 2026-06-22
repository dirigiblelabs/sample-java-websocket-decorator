package demo.websocket;

import java.util.Map;

import org.eclipse.dirigible.components.base.spring.BeanProvider;
import org.eclipse.dirigible.sdk.http.Controller;
import org.eclipse.dirigible.sdk.http.Get;
import org.eclipse.dirigible.engine.java.websocket.JavaWebsocketRegistry;

/**
 * REST endpoint that reports whether both websocket handlers were registered in the
 * {@code JavaWebsocketRegistry} after publish — the self-describing {@link ChatHandler} (endpoint
 * {@code "java-chat"}) and the method-level {@code TickerHandler} (endpoint {@code "java-ticker"}).
 *
 * <p>
 * {@code GET /services/java/sample-java-websocket-decorator/demo/websocket/WebsocketStatus/status}
 * returns {@code {"chat": true, "ticker": true}} when both handlers are active.
 */
@Controller
public class WebsocketStatus {

    @Get("/status")
    public Map<String, Object> status() {
        JavaWebsocketRegistry registry = BeanProvider.getBean(JavaWebsocketRegistry.class);
        return Map.of(
                "chat", registry.contains(ChatHandler.ENDPOINT), // interface style (ChatHandler)
                "ticker", registry.contains("java-ticker")); // annotation style (TickerHandler @OnX)
    }

}
