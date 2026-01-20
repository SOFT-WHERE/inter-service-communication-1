package com.example.consumer.restTemplate;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class RestTemplateClient {

    private final RestTemplate restTemplate;

//    public RestTemplateClient(RestTemplate restTemplate) {
//        this.restTemplate = restTemplate;
//    }

//    private static final String PRODUCER_URL="http://localhost:8081";

    private static final String PRODUCER_URL="http://producer";

    public String getInstanceInfo(){
        return restTemplate.getForObject(PRODUCER_URL+"/instance-info", String.class);
    }
}
