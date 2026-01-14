package com.company.server_app.controller;

import com.company.server_app.dto.EchoRequest;
import com.company.server_app.dto.EchoResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping("/api/health")
    public String salud(){
        return "Ok";
    }

    @PostMapping("/api/echo")
        public EchoResponse response(@RequestBody EchoRequest request) {
        String msg = request.getMensaje();
        int longitud;
        if (msg != null){
            longitud = msg.length();
        }
        else {
            longitud = -1;
        }
        return new EchoResponse(msg, longitud);
    }

}
