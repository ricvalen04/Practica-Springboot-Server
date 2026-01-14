package com.company.server_app.service;

import com.company.server_app.dto.EchoResponse;
import org.springframework.stereotype.Service;

@Service
public class EchoService {

    public EchoResponse procesar_mensaje(String mensaje){
        if (mensaje == null){
            return new EchoResponse(null, -1);
        }

        int longitud = mensaje.length();
        return new EchoResponse(mensaje, longitud);
    }
}
