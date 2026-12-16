package com.pluralsight.sneakerdrops2.controller;

import com.pluralsight.sneakerdrops2.model.Catalog;
import com.pluralsight.sneakerdrops2.services.CatalogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

public class Catalogcontroller {

    @RestController
    @RequestMapping("/catalog")
    public class CatalogController {

        private final CatalogService catalogService;

        public CatalogController(CatalogService catalogService) {
            this.catalogService = catalogService;
        }

        @GetMapping
        public Catalog getCatalog() {
            return catalogService.getCatalog();
        }
    }

}
