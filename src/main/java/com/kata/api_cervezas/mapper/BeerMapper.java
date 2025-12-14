package com.kata.api_cervezas.mapper;

import com.kata.api_cervezas.dto.BeerDTO;
import com.kata.api_cervezas.model.Beer;
import org.springframework.stereotype.Component;

@Component
public class BeerMapper {

    public BeerDTO toDTO(Beer beer) {
        if (beer == null) return null;
        
        BeerDTO dto = new BeerDTO();
        dto.setId(beer.getId());
        dto.setName(beer.getName());
        dto.setDescript(beer.getDescript());
        dto.setAbv(beer.getAbv());
        dto.setIbu(beer.getIbu());

        if (beer.getCategory() != null) {
            dto.setCategoryName(beer.getCategory().getCatName());
        }
        if (beer.getBrewery() != null) {
            dto.setBreweryName(beer.getBrewery().getName());
        }
        
        return dto;
    }

    public Beer toEntity(BeerDTO dto) {
        if (dto == null) return null;

        Beer beer = new Beer();
        beer.setId(dto.getId());
        beer.setName(dto.getName());
        beer.setDescript(dto.getDescript());
        beer.setAbv(dto.getAbv());
        beer.setIbu(dto.getIbu());
        
        return beer;
    }
}
