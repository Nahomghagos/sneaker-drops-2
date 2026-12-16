package com.pluralsight.sneakerdrops2.services;

import com.pluralsight.sneakerdrops2.model.Brand;
import com.pluralsight.sneakerdrops2.model.Headquarters;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class Brandservice {
    private final List<Brand> brands;

    public Brandservice() {
        brands = new ArrayList<>();

        brands.add(new Brand(1, "Nike", new Headquarters("Beaverton", "United States")));
        brands.add(new Brand(2, "Lacoste", new Headquarters("Paris", "France")));
        brands.add(new Brand(3, "New Balance", new Headquarters("Boston", "United States")));
        brands.add(new Brand(4, "Fila", new Headquarters("Seoul", "South Korea")));
    }

    public List<Brand> getAll() {
        return brands;
    }
}
