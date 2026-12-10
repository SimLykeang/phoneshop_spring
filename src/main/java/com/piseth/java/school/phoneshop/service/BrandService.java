package com.piseth.java.school.phoneshop.service;

import java.util.List;

import com.piseth.java.school.phoneshop.entity.Brand;

public interface BrandService {
	Brand create(Brand brand);
	Brand getById(Integer id);
	Brand update(Integer id, Brand brandUpdate);
	List<Brand> getBrands();
	List<Brand> getBrands(String name);
}

// service mean business layer