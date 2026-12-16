package com.pluralsight.sneakerdrops2.services;

import com.pluralsight.sneakerdrops2.model.Catalog;
import org.springframework.stereotype.Service;

@Service
public class CatalogService {

    private final Sneakerservice sneakerService;
    private final Brandservice brandService;

    public CatalogService(Sneakerservice sneakerService, Brandservice brandService) {
        this.sneakerService = sneakerService;
        this.brandService = brandService;
    }

    public Catalog getCatalog() {
        return new Catalog(
                sneakerService.getAll(),
                brandService.getAll()
        );
    }
}
