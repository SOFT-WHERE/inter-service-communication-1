package com.example.producer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping
@RestController
public class InstanceController {

    @Value("${server.port}")
    private String port;

    private String id=java.util.UUID.randomUUID().toString();

    @GetMapping("/instance-info")
    public String getInstance(){
        System.out.println("produced from port:"+port);
        return "port: "+port+" ID: "+id;
    }
}
