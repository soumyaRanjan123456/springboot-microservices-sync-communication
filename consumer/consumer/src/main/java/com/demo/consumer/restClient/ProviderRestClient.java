package com.demo.consumer.restClient;

import lombok.AllArgsConstructor;
import org.springframework.web.client.RestClient;
@AllArgsConstructor
public class ProviderRestClient {
    private final RestClient restClient;
    public String getInstanceInfo()
    {
       return restClient.get()
               .uri("/instance-info")
               .retrieve()
               .body(String.class);
    }
}
