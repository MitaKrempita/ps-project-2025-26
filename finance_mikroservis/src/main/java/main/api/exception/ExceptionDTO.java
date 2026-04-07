package main.api.exception;


public class ExceptionDTO {
    private String status;
    private String message;
    private String timestamp;
    private String error;

    public ExceptionDTO(String status, String message, String timestamp, String error) {
        this.status = status;
        this.message = message;
        this.timestamp = timestamp;
        this.error = error;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
    public String getError() {
        return error;
    }
    public void setError(String error) {
        this.error = error;
    }
}
