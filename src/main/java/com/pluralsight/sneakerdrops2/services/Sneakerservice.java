package com.pluralsight.sneakerdrops2.services;

import com.pluralsight.sneakerdrops2.model.Sneaker;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
;
@Service
public class Sneakerservice {
    private final List<Sneaker> sneakers = new ArrayList<>();

    public Sneakerservice() {
        sneakers.add(new Sneaker(1,"nike","Air Maz 90",new BigDecimal("130.00")));
        sneakers.add(new Sneaker(2,"nike","Air Jordan 1 High",new BigDecimal("180.00")));
        sneakers.add(new Sneaker(3,"Lacoste ","carnaby",new BigDecimal("100.00")));
        sneakers.add(new Sneaker(4,"New Balance","990",new BigDecimal("200.00")));
        sneakers.add(new Sneaker(5,"Fila","Disruptor",new BigDecimal("150.00")));

    } public List<Sneaker> getAll(){
        return sneakers;
    }

}
