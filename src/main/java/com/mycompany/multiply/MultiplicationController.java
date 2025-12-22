package com.mycompany.multiply;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class MultiplicationController {

    @GetMapping("/multiply")
    public BigDecimal multiply(
            @RequestParam("x") BigDecimal x,
            @RequestParam("y") BigDecimal y
    ) {
        return x.multiply(y);
    }
}


