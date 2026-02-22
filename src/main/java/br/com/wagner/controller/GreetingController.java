package br.com.wagner.controller;

import java.util.concurrent.atomic.AtomicLong;

import br.com.wagner.config.GreetingConfiguration;
import br.com.wagner.model.Greeting;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {


    private static final String template = "%s , %s!";
    private final AtomicLong counter = new AtomicLong();


    @Autowired
    private GreetingConfiguration configuration;


    //http://localhost:9090/greeting?name=Spring%20Boot
    @RequestMapping("/greeting")
    public Greeting greeting(
        @RequestParam(value = "name", defaultValue = "") 
        String name){
            if(name.isEmpty()) name = configuration.defaultValue();
            return new Greeting(counter.incrementAndGet(), String.format(template, 
                configuration.greeting(),
                name));
    }
    
}
