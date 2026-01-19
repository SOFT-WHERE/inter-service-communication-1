package com.example.consumer.restClient;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class ProducerRestClient {

    private final RestClient restClient;

    public String getInstanceInfo(){
        return restClient.get().uri("/instance-info").retrieve().body(String.class);
    }


}
