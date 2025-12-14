package com.kata.api_cervezas.controller;

import com.kata.api_cervezas.dto.BeerDTO;
import com.kata.api_cervezas.mapper.BeerMapper;
import com.kata.api_cervezas.model.Beer;
import com.kata.api_cervezas.service.BeerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cervezas")
public class BeerController {

    @Autowired
    private BeerService beerService;

    @Autowired
    private BeerMapper beerMapper;

    @GetMapping
    public List<BeerDTO> getAllBeers() {
        return beerService.findAll().stream()
                .map(beer -> beerMapper.toDTO(beer))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BeerDTO> getBeerById(@PathVariable Long id) {
        return beerService.findById(id)
                .map(beer -> ResponseEntity.ok(beerMapper.toDTO(beer)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<BeerDTO> createBeer(@RequestBody BeerDTO beerDTO) {
        Beer beerEntity = beerMapper.toEntity(beerDTO);
        
        Beer savedBeer = beerService.save(beerEntity);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(beerMapper.toDTO(savedBeer));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BeerDTO> updateBeer(@PathVariable Long id, @RequestBody BeerDTO beerDTO) {
        Beer beerDetails = beerMapper.toEntity(beerDTO);
        
        return beerService.update(id, beerDetails)
                .map(updatedBeer -> ResponseEntity.ok(beerMapper.toDTO(updatedBeer)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBeer(@PathVariable Long id) {
        if (beerService.delete(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
