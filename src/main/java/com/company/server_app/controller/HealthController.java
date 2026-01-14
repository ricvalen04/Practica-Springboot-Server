package com.company.server_app.controller;

import com.company.server_app.dto.EchoRequest;
import com.company.server_app.dto.EchoResponse;
import com.company.server_app.service.EchoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    private final EchoService echoService;

    public HealthController(EchoService echoService){
        this.echoService = echoService;
    }

    @GetMapping("/api/health")
    public String salud(){
        return "Ok";
    }

    @PostMapping("/api/echo")
        public EchoResponse response(@RequestBody EchoRequest request) {
        return echoService.procesar_mensaje(request.getMensaje());
    }

}
