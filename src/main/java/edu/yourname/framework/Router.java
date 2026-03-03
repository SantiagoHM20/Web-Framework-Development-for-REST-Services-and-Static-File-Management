package edu.yourname.framework;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Router {

    private final Map<String, RouteHandler> getRoutes = new HashMap<>();

    public void registerGet(String path, RouteHandler handler) {
        if (path == null || path.isBlank() || handler == null) {
            return;
        }
        String normalized = normalize(path);
        getRoutes.put(normalized, handler);
    }

    public Optional<RouteHandler> resolveGet(String requestPath) {
        String normalized = normalize(requestPath);
        RouteHandler direct = getRoutes.get(normalized);
        if (direct != null) {
            return Optional.of(direct);
        }

        String withoutPrefix = stripFirstSegment(normalized);
        RouteHandler prefixed = getRoutes.get(withoutPrefix);
        return Optional.ofNullable(prefixed);
    }

    String normalize(String path) {
        if (path == null || path.isBlank()) {
            return "/";
        }
        String trimmed = path.trim();
        if (!trimmed.startsWith("/")) {
            trimmed = "/" + trimmed;
        }
        if (trimmed.length() > 1 && trimmed.endsWith("/")) {
            trimmed = trimmed.substring(0, trimmed.length() - 1);
        }
        return trimmed;
    }

    private String stripFirstSegment(String path) {
        if (path == null || path.isBlank() || "/".equals(path)) {
            return "/";
        }
        String noStart = path.startsWith("/") ? path.substring(1) : path;
        int slash = noStart.indexOf('/');
        if (slash < 0) {
            return "/";
        }
        return "/" + noStart.substring(slash + 1);
    }
}
