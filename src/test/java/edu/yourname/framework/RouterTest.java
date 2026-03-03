package edu.yourname.framework;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RouterTest {

    @Test
    void shouldResolveDirectRoute() {
        Router router = new Router();
        router.registerGet("/hello", (req, res) -> "ok");

        Optional<RouteHandler> handler = router.resolveGet("/hello");
        assertTrue(handler.isPresent());
    }

    @Test
    void shouldResolveRouteWithAppPrefix() {
        Router router = new Router();
        router.registerGet("/pi", (req, res) -> "3.14");

        Optional<RouteHandler> handler = router.resolveGet("/App/pi");

        assertTrue(handler.isPresent());
        String body = handler.get().handle(Request.fromRequestLine("GET /App/pi HTTP/1.1"), new Response());
        assertEquals("3.14", body);
    }
}
