package demo.websocket;

import java.util.Map;

import org.eclipse.dirigible.components.base.spring.BeanProvider;
import org.eclipse.dirigible.sdk.http.Controller;
import org.eclipse.dirigible.sdk.http.Get;
import org.eclipse.dirigible.engine.java.websocket.JavaWebsocketRegistry;

/**
 * REST endpoint that reports whether {@link ChatHandler} was registered in the
 * {@code JavaWebsocketRegistry} after publish.
 *
 * <p>
 * {@code GET /services/java/sample-java-websocket-decorator/demo/websocket/WebsocketStatus/status}
 * returns {@code {"registered": true}} when the {@code "java-chat"} handler is active.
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
