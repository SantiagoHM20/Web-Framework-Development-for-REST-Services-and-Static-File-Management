package edu.yourname.framework;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StaticFileHandlerTest {

    @Test
    void shouldResolveExistingStaticFile() {
        StaticFileHandler handler = new StaticFileHandler();
        handler.configure("/webroot");

        Optional<StaticFileHandler.StaticResource> resource = handler.resolve("/index.html");

        assertTrue(resource.isPresent());
        String content = new String(resource.get().getContent(), StandardCharsets.UTF_8);
        assertTrue(content.contains("MyFramework activo"));
    }

    @Test
    void shouldReturnEmptyWhenFileDoesNotExist() {
        StaticFileHandler handler = new StaticFileHandler();
        handler.configure("/webroot");

        Optional<StaticFileHandler.StaticResource> resource = handler.resolve("/missing.txt");

        assertFalse(resource.isPresent());
    }
}
