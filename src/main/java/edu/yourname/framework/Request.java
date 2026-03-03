package edu.yourname.framework;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Request {

    private final String method;
    private final String rawTarget;
    private final String protocol;
    private final String path;
    private final String query;
    private final Map<String, String> queryParams;

    private Request(String method, String rawTarget, String protocol, String path, String query, Map<String, String> queryParams) {
        this.method = method;
        this.rawTarget = rawTarget;
        this.protocol = protocol;
        this.path = path;
        this.query = query;
        this.queryParams = queryParams;
    }

    public static Request fromRequestLine(String requestLine) {
        if (requestLine == null || requestLine.isBlank()) {
            return new Request("GET", "/", "HTTP/1.1", "/", "", new HashMap<>());
        }

        String[] tokens = requestLine.split(" ");
        String method = tokens.length > 0 ? tokens[0] : "GET";
        String target = tokens.length > 1 ? tokens[1] : "/";
        String protocol = tokens.length > 2 ? tokens[2] : "HTTP/1.1";

        int queryStart = target.indexOf('?');
        String path = queryStart >= 0 ? target.substring(0, queryStart) : target;
        String query = queryStart >= 0 && queryStart < target.length() - 1 ? target.substring(queryStart + 1) : "";

        if (path.isBlank()) {
            path = "/";
        }

        return new Request(method, target, protocol, path, query, parseQuery(query));
    }

    private static Map<String, String> parseQuery(String query) {
        if (query == null || query.isBlank()) {
            return Collections.emptyMap();
        }
        Map<String, String> values = new HashMap<>();
        String[] parts = query.split("&");
        for (String part : parts) {
            if (part == null || part.isBlank()) {
                continue;
            }
            String[] keyValue = part.split("=", 2);
            String key = decodeSafe(keyValue[0]);
            String value = keyValue.length > 1 ? decodeSafe(keyValue[1]) : "";
            if (!key.isBlank()) {
                values.put(key, value);
            }
        }
        return values;
    }

    private static String decodeSafe(String value) {
        try {
            return URLDecoder.decode(value, StandardCharsets.UTF_8.name());
        } catch (UnsupportedEncodingException | IllegalArgumentException e) {
            return value;
        }
    }

    public String getMethod() {
        return method;
    }

    public String getRawTarget() {
        return rawTarget;
    }

    public String getProtocol() {
        return protocol;
    }

    public String getPath() {
        return path;
    }

    public String getQuery() {
        return query;
    }

    public String getValues(String name) {
        return queryParams.get(name);
    }

    public Map<String, String> getQueryParams() {
        return Collections.unmodifiableMap(queryParams);
    }
}
