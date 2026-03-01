package com.beerapp.beer_app_backend.controller;

import com.beerapp.beer_app_backend.model.Beer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/beer")
public class beerController {

    // Store beers by name
    private Map<String, Beer> beerCollection = new HashMap<>();

    @PostMapping("/add")
    public String addBeer(
            @RequestParam String name,
            @RequestParam double price,
            @RequestParam int quantity) {

        Beer beer = new Beer(name, price, quantity);
        beerCollection.put(name, beer);

        return "Added " + name + " to beer collection";
    }

    @GetMapping("/get")
    public Beer getBeer(@RequestParam String name) {
        return beerCollection.get(name);
    }

    @GetMapping("/all")
    public Map<String, Beer> getAllBeers() {
        return beerCollection;
    }


    @GetMapping("/test-delay")
    public ResponseEntity<String> slow(
            @RequestParam(defaultValue = "3") int seconds) {

        try {
            Thread.sleep(seconds * 1000L);  // convert seconds → milliseconds
            return ResponseEntity.ok("Delayed for " + seconds + " seconds");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();  // restore interrupt flag
            return ResponseEntity
                    .status(500)
                    .body("Delay interrupted");
        }
    }
}
