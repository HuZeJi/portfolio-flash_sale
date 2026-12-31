package com.victorhugojimenez.gateway;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
class HelloController {
    @GetMapping("/internal/hello")
    Mono<String> hello() {
        return Mono.just("Hello World");
    }
}
