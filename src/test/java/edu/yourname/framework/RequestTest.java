package edu.yourname.framework;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class RequestTest {

    @Test
    void shouldParseQueryParams() {
        Request request = Request.fromRequestLine("GET /hello?name=Pedro&city=Bogota HTTP/1.1");

        assertEquals("/hello", request.getPath());
        assertEquals("name=Pedro&city=Bogota", request.getQuery());
        assertEquals("Pedro", request.getValues("name"));
        assertEquals("Bogota", request.getValues("city"));
    }

    @Test
    void shouldHandleNoQueryParams() {
        Request request = Request.fromRequestLine("GET /pi HTTP/1.1");

        assertEquals("/pi", request.getPath());
        assertNull(request.getValues("name"));
    }
}
