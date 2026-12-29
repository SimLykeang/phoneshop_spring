package com.piseth.java.school.phoneshop.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.piseth.java.school.phoneshop.entity.Brand;

@DataJpaTest
public class BrandRepositoryTest {
	
	@Autowired
	private BrandRepository brandRepository;
	@Test
	public void testFindByNameLike() {
		//Given
		Brand brand = new Brand();
		brand.setName("Apple");
		brandRepository.save(brand);
		// When 
		List<Brand> brands = brandRepository.findByNameLike("%A%");
		// Then
		assertEquals(1, brands.size());
		assertEquals("Apple", brands.get(0).getName());
		assertEquals(1, brands.get(0).getId());
		
	}
}
