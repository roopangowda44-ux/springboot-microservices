package com.interview.cloudgateway;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class FallBackController {

    @RequestMapping("/orderfallBack")
    public Mono<String> orderServiceFallBack(){
        return Mono.just("Order service is taking too long to respond or down, Please try again later");
    }

    @RequestMapping("/paymentfallBack")
    public Mono<String> paymentServiceFallBack(){
        return Mono.just("Payment service is taking too long to respond or down, Please try again later");
    }
}
