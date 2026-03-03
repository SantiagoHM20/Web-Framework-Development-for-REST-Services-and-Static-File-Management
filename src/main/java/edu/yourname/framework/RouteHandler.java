package edu.yourname.framework;

@FunctionalInterface
public interface RouteHandler {
    String handle(Request req, Response res);
}
