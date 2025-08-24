package org.example.webservice_uppgifter_lektion_3;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CounterController {

    @GetMapping("/counter")
    public Counter counter() {
        return new Counter(1, 2);
    }
}
