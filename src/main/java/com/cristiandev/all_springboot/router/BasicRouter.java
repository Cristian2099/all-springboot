package com.cristiandev.all_springboot.router;

import com.cristiandev.all_springboot.model.dto.GreetingDTO;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BasicRouter {

    AtomicInteger count = new AtomicInteger();

    @GetMapping("/greetings")
    public GreetingDTO greeting() {

        return new GreetingDTO(count.getAndIncrement(), "Hello, World!");
    }
}
