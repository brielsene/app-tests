package br.com.app_tests.controller;

import org.slf4j.Logger;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/initial")
public class InitialController {
    Logger logger = org.slf4j.LoggerFactory.getLogger(InitialController.class);
    @GetMapping
    public String initial() {

        logger.info("Accessing the initial endpoint");
        return "Hello World!";
    }
}
