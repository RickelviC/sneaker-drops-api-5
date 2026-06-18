package com.pluralsight.sneakerdropsapi5.controllers;



import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.service.SneakerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/sneakers")
@CrossOrigin
public class SneakerController {
    private final SneakerService service;

    public SneakerController(SneakerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Sneaker> getAll(@RequestParam(required = false) Integer releaseYear,
                                @RequestParam(required = false) String brand,
                                @RequestParam(required = false) Double minPrice,
                                @RequestParam(required = false) String sort) {
        return service.search(releaseYear, brand, minPrice, sort);
    }

    @GetMapping("/{id}")
    public Sneaker getById(@PathVariable long id) {
        Sneaker sneaker = service.byId(id);
        if (sneaker == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No game with id " + id);
        }
        return sneaker;
    }

    @PostMapping
    public ResponseEntity<Sneaker> create(@RequestBody Sneaker sneaker) {
        Sneaker saved = service.makeSneaker(sneaker);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public Sneaker update(@PathVariable long id, @RequestBody Sneaker sneaker) {

        Sneaker saved = service.updateSneaker(id, sneaker);
        if (saved == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No game with id " + id);
        }
        return saved;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        if (service.byId(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No game with id " + id);
        }
        service.deleteSneaker(id);
        return ResponseEntity.noContent().build();
    }
}
