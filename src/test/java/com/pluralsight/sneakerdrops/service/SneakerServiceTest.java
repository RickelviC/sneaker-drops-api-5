package com.pluralsight.sneakerdrops.service;

import com.pluralsight.sneakerdrops.data.BrandRepository;
import com.pluralsight.sneakerdrops.data.SneakerRepository;
import com.pluralsight.sneakerdrops.models.Brand;
import com.pluralsight.sneakerdrops.models.Sneaker;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.Model;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SneakerServiceTest {

    @Mock
    private SneakerRepository sneakerRepository;

    @Mock
    private BrandRepository brandRepository;

    @InjectMocks
    private SneakerService sneakerService;

    @Test
    void search_MinPriceFilter_ReturnsOnlyHigherPrices() {
        // Arrange
        Sneaker sneaker2 = new Sneaker("Air Force 1", 109.99, 1982, new Brand("Nike"));
        Sneaker sneaker = new Sneaker("Air Max 90", 129.99, 1990, new Brand("Nike"));
        Sneaker sneaker3 = new Sneaker("Dunk Low", 119.99, 1985, new Brand("Nike"));
        when(sneakerRepository.findAll()).thenReturn(List.of(sneaker, sneaker2,sneaker3));
        // Act
        List<Sneaker> found = sneakerService.search(null, null, 115.0, null);
        // Assert
        assertEquals(1, found.size());
        assertEquals(sneaker2, found.get(0).getModel());
    }
}