package com.mirakav.runbook_executor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from my runbook executor!";
}

    @GetMapping("/steps")
    public List<String> steps() {
        return Arrays.stream(AllowedStep.values())
                .map(AllowedStep::getStepName)
                .toList();
    }
}
