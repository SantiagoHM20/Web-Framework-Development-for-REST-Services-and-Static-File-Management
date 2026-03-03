package edu.yourname.framework;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

public class StaticFileHandler {

    private String staticFolder;

    public void configure(String folder) {
        if (folder == null || folder.isBlank()) {
            this.staticFolder = null;
            return;
        }
        String normalized = folder.trim();
        if (!normalized.startsWith("/")) {
            normalized = "/" + normalized;
        }
        if (normalized.endsWith("/")) {
            normalized = normalized.substring(0, normalized.length() - 1);
        }
        this.staticFolder = normalized;
    }

    public Optional<StaticResource> resolve(String requestPath) {
        if (staticFolder == null || staticFolder.isBlank()) {
            return Optional.empty();
        }

        String normalizedPath = normalizeRequestPath(requestPath);
        if (normalizedPath.contains("..")) {
            return Optional.empty();
        }

        String resourcePath = staticFolder + normalizedPath;
        try (InputStream is = StaticFileHandler.class.getResourceAsStream(resourcePath)) {
            if (is == null) {
                return Optional.empty();
            }
            byte[] content = is.readAllBytes();
            String mimeType = URLConnection.guessContentTypeFromName(resourcePath);
            if (mimeType == null) {
                mimeType = "text/plain; charset=UTF-8";
            } else if (mimeType.startsWith("text/")) {
                mimeType = mimeType + "; charset=UTF-8";
            }
            return Optional.of(new StaticResource(content, mimeType));
        } catch (IOException e) {
            return Optional.of(new StaticResource("Static resource read error".getBytes(StandardCharsets.UTF_8), "text/plain; charset=UTF-8"));
        }
    }

    String normalizeRequestPath(String requestPath) {
        if (requestPath == null || requestPath.isBlank() || "/".equals(requestPath)) {
            return "/index.html";
        }
        String normalized = requestPath.startsWith("/") ? requestPath : "/" + requestPath;
        return normalized.endsWith("/") ? normalized + "index.html" : normalized;
    }

    public static class StaticResource {
        private final byte[] content;
        private final String mimeType;

        public StaticResource(byte[] content, String mimeType) {
            this.content = content;
            this.mimeType = mimeType;
        }

        public byte[] getContent() {
            return content;
        }

        public String getMimeType() {
            return mimeType;
        }
    }
}
