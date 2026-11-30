package com.example.arbackend;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/list")
public class LinkedListController {
    private final LinkedListService service = new LinkedListService();

    @GetMapping("/insertHead/{value}")
    public Map<String, Object> insertHead(@PathVariable int value) { return service.insertHead(value); }

    @GetMapping("/insertTail/{value}")
    public Map<String, Object> insertTail(@PathVariable int value) { return service.insertTail(value); }

    @GetMapping("/delete/{value}")
    public Map<String, Object> delete(@PathVariable int value) { return service.delete(value); }

    @GetMapping("/state")
    public Map<String, Object> state() { return service.state(); }
}