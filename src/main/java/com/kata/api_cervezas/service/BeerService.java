package com.kata.api_cervezas.service;

import com.kata.api_cervezas.model.Beer;
import com.kata.api_cervezas.repository.BeerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BeerService {

    @Autowired
    private BeerRepository beerRepository;

    public List<Beer> findAll() {
        return beerRepository.findAll();
    }

    public Optional<Beer> findById(Long id) {
        return beerRepository.findById(id);
    }

    public Beer save(Beer beer) {
        if (beer.getAddUser() == null) beer.setAddUser(0);
        if (beer.getLastMod() == null) beer.setLastMod(LocalDateTime.now());
        if (beer.getFilepath() == null) beer.setFilepath("");
        if (beer.getUpc() == null) beer.setUpc(0f);
        if (beer.getSrm() == null) beer.setSrm(0f);
        if (beer.getIbu() == null) beer.setIbu(0f);
        
        return beerRepository.save(beer);
    }

    public Optional<Beer> update(Long id, Beer beerDetails) {
        return beerRepository.findById(id).map(existingBeer -> {
            existingBeer.setName(beerDetails.getName());
            existingBeer.setDescript(beerDetails.getDescript());
            existingBeer.setAbv(beerDetails.getAbv());
            
            if (beerDetails.getBrewery() != null) existingBeer.setBrewery(beerDetails.getBrewery());
            if (beerDetails.getCategory() != null) existingBeer.setCategory(beerDetails.getCategory());
            if (beerDetails.getStyle() != null) existingBeer.setStyle(beerDetails.getStyle());

            existingBeer.setLastMod(LocalDateTime.now());
            
            return beerRepository.save(existingBeer);
        });
    }

    public boolean delete(Long id) {
        if (beerRepository.existsById(id)) {
            beerRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
