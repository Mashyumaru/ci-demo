package com.example.cidemo.service;

import com.example.cidemo.exception.ProductNotFoundException;
import com.example.cidemo.model.Product;
import com.example.cidemo.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Tests unitaires - ProductService")
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    private Product product;

    @BeforeEach
    void setUp() {
        product = Product.builder()
                .id(1L)
                .name("Laptop")
                .description("Un super laptop")
                .price(999.99)
                .stock(10)
                .build();
    }

    @Test
    @DisplayName("getAllProducts - retourne la liste complète")
    void getAllProducts_shouldReturnAllProducts() {
        when(productRepository.findAll()).thenReturn(List.of(product));

        List<Product> result = productService.getAllProducts();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Laptop");
        verify(productRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("getProductById - retourne le produit si trouvé")
    void getProductById_shouldReturnProduct_whenExists() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        Product result = productService.getProductById(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Laptop");
    }

    @Test
    @DisplayName("getProductById - lance une exception si non trouvé")
    void getProductById_shouldThrowException_whenNotExists() {
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.getProductById(99L))
                .isInstanceOf(ProductNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    @DisplayName("createProduct - sauvegarde et retourne le produit")
    void createProduct_shouldSaveAndReturnProduct() {
        when(productRepository.save(product)).thenReturn(product);

        Product result = productService.createProduct(product);

        assertThat(result.getName()).isEqualTo("Laptop");
        verify(productRepository, times(1)).save(product);
    }

    @Test
    @DisplayName("updateProduct - met à jour le produit existant")
    void updateProduct_shouldUpdateProduct_whenExists() {
        Product updated = Product.builder()
                .name("Laptop Pro")
                .description("Version améliorée")
                .price(1299.99)
                .stock(5)
                .build();

        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productRepository.save(any(Product.class))).thenAnswer(inv -> inv.getArgument(0));

        Product result = productService.updateProduct(1L, updated);

        assertThat(result.getName()).isEqualTo("Laptop Pro");
        assertThat(result.getPrice()).isEqualTo(1299.99);
    }

    @Test
    @DisplayName("deleteProduct - supprime le produit existant")
    void deleteProduct_shouldDelete_whenExists() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        productService.deleteProduct(1L);

        verify(productRepository, times(1)).delete(product);
    }

    @Test
    @DisplayName("searchByName - retourne les produits correspondants")
    void searchByName_shouldReturnMatchingProducts() {
        when(productRepository.findByNameContainingIgnoreCase("lap")).thenReturn(List.of(product));

        List<Product> result = productService.searchByName("lap");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).containsIgnoringCase("lap");
    }

    @Test
    @DisplayName("getAvailableProducts - retourne les produits en stock")
    void getAvailableProducts_shouldReturnInStockProducts() {
        when(productRepository.findByStockGreaterThan(0)).thenReturn(List.of(product));

        List<Product> result = productService.getAvailableProducts();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getStock()).isGreaterThan(0);
    }
}
