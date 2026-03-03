package edu.yourname.framework;

public class Response {

    private int statusCode = 200;
    private String contentType = "text/plain; charset=UTF-8";

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        if (contentType != null && !contentType.isBlank()) {
            this.contentType = contentType;
        }
    }

    public static String reasonPhrase(int code) {
        return switch (code) {
            case 200 -> "OK";
            case 404 -> "Not Found";
            case 400 -> "Bad Request";
            case 500 -> "Internal Server Error";
            default -> "OK";
        };
    }
}
