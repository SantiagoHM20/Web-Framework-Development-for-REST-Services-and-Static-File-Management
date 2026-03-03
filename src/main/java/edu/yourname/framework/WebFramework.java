package edu.yourname.framework;

public final class WebFramework {

    private static final Router ROUTER = new Router();
    private static final StaticFileHandler STATIC_FILES = new StaticFileHandler();

    private static volatile boolean started = false;
    private static int port = 8080;

    private WebFramework() {
    }

    public static void get(String path, RouteHandler handler) {
        ROUTER.registerGet(path, handler);
        ensureStarted();
    }

    public static void staticfiles(String folder) {
        STATIC_FILES.configure(folder);
        ensureStarted();
    }

    public static synchronized void port(int value) {
        if (!started && value > 0 && value <= 65535) {
            port = value;
        }
    }

    private static synchronized void ensureStarted() {
        if (started) {
            return;
        }
        started = true;
        Thread serverThread = new Thread(() -> {
            HttpServer server = new HttpServer(ROUTER, STATIC_FILES, port);
            server.start();
        }, "myframework-http-server");
        serverThread.setDaemon(false);
        serverThread.start();
    }
}
