package com.example.arbackend;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/queue")
public class QueueController {
    private final QueueService service = new QueueService();

    @GetMapping("/enqueue/{value}")
    public Map<String, Object> enqueue(@PathVariable int value) {
        return service.enqueue(value);
    }

    @GetMapping("/dequeue")
    public Map<String, Object> dequeue() {
        return service.dequeue();
    }

    @GetMapping("/state")
    public Map<String, Object> state() {
        return service.state();
    }
}