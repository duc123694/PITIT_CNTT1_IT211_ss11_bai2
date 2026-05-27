package com.bank.digital.transaction;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    ProductService.ProductRepository productRepository;

    @InjectMocks
    ProductService productService;

    ProductService.Product testProduct;

    @BeforeEach
    void setUp() {
        testProduct = new ProductService.Product("P001", 10);
    }

    //1 Happy Path thêm tồn kho
    @Test
    void updateStock_AddStock_ReturnNewStock() {
        when(productRepository.findById("P001")).thenReturn(Optional.of(testProduct));

        when(productRepository.save(any())).thenReturn(testProduct);

        int result = productService.updateStock("P001", 5);

        assertThat(result).isEqualTo(15);

        verify(productRepository).save(testProduct);
    }

    //2 Happy Path trừ tồn kho
    @Test
    void updateStock_SubtractStock_ReturnNewStock() {

        when(productRepository.findById("P001")).thenReturn(Optional.of(testProduct));

        when(productRepository.save(any())).thenReturn(testProduct);

        int result = productService.updateStock("P001", -3);

        assertThat(result).isEqualTo(7);

        verify(productRepository).save(testProduct);
    }

    //3 Trừ quá số lượng hiện có
    @Test
    void updateStock_SubtractTooMuch_ThrowsException() {

        when(productRepository.findById("P001")).thenReturn(Optional.of(testProduct));

        assertThatThrownBy(() -> productService.updateStock("P001", -15))

                .isInstanceOf(IllegalArgumentException.class).hasMessage("Resulting stock would be negative");

        verify(productRepository,never()).save(any());
    }

    //4 Sản phẩm không tồn tại
    @Test
    void updateStock_ProductNotFound() {

        when(productRepository.findById("P001")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.updateStock("P001", 5))

                .isInstanceOf(IllegalArgumentException.class)

                .hasMessage("Product not found with ID: P001");

        verify(productRepository,never()).save(any());
    }

    //5 Verify save được gọi
    @Test
    void updateStock_SaveCalled() {

        when(productRepository.findById("P001")).thenReturn(Optional.of(testProduct));

        when(productRepository.save(any())).thenReturn(testProduct);

        productService.updateStock("P001", 2);

        verify(productRepository, times(1)).save(testProduct);
    }

}