package com.company.server_app.dto;

public class EchoResponse {
    private String mensaje_recibido;
    private int longitud;

    public EchoResponse(String mensaje_recibido, int longitud){
        this.mensaje_recibido = mensaje_recibido;
        this.longitud = longitud;
    }

    public String getMensaje_recibido() {
        return mensaje_recibido;
    }

    public int getLongitud(){
        return longitud;
    }
}
