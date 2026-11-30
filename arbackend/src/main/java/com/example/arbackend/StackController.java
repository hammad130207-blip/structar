package com.example.arbackend;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/stack")
public class StackController {
    private final StackService service = new StackService();

    @GetMapping("/push/{value}")
    public Map<String, Object> push(@PathVariable int value) {
        return service.push(value);
    }

    @GetMapping("/pop")
    public Map<String, Object> pop() {
        return service.pop();
    }
        @GetMapping("/state")
    public Map<String, Object> state() {
        return service.state();
    }
}