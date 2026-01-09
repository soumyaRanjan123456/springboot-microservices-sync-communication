package com.demo.consumer.restClient;

import com.demo.consumer.feign.ProviderFeignClient;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rest-client")
@RequiredArgsConstructor
public class RestClientController {

    private final ProviderFeignClient providerFeignClient;

    @GetMapping("/instance")
    public String getInstance() {
        return providerFeignClient.getInstanceInfo();
    }
}
