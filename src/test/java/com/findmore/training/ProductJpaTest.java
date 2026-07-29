package com.findmore.training;

import com.findmore.training.product.ProductEntity;
import com.findmore.training.product.ProductRepository;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ProductJpaTest {
    @Autowired ProductRepository repository;

    @Test
    void entityShouldHaveJpaAnnotations() throws Exception {
        assertNotNull(ProductEntity.class.getAnnotation(Entity.class));
        assertNotNull(ProductEntity.class.getDeclaredField("id").getAnnotation(Id.class));
        assertNotNull(ProductEntity.class.getDeclaredField("id").getAnnotation(GeneratedValue.class));
        assertTrue(JpaRepository.class.isAssignableFrom(ProductRepository.class));
    }

    @Test
    void shouldPersistProduct() {
        ProductEntity saved = repository.save(new ProductEntity("Mouse", BigDecimal.TEN, 5));

        assertNotNull(saved.getId());
        assertEquals("Mouse", repository.findById(saved.getId()).orElseThrow().getName());
    }
}
