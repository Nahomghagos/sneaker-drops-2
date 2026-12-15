package com.pluralsight.sneakerdrops2.controller;

import com.pluralsight.sneakerdrops2.model.Sneaker;
import com.pluralsight.sneakerdrops2.services.Sneakerservice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/sneakers")
public class SneakerController {

        private final Sneakerservice sneakerService;

    public SneakerController( Sneakerservice sneakerService1) {
        this.sneakerService = sneakerService1;
        }

        @GetMapping
        public List<Sneaker> getAll() {
            return sneakerService.getAll();
        }

    }

