package com.pluralsight.sneakerdrops2.controller;


import com.pluralsight.sneakerdrops2.model.Headquarters;
import com.pluralsight.sneakerdrops2.model.Brand;
import com.pluralsight.sneakerdrops2.services.Brandservice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping
public class BrandController {
    private final Brandservice brandservice;

    public BrandController(Brandservice brandservice) {
        this.brandservice = brandservice;
    }

    @GetMapping
    public List<Brand> getAll() {
        return brandservice.getAll();
    }

}
