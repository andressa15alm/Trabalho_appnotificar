package br.edu.famapr.AppFamapr.dto;

public class RetPadrao {

    boolean error;
    String message;


    public boolean isError() {
        return error;
    }

    public void setError(boolean error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

}
