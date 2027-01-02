package com.piseth.java.school.phoneshop.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.piseth.java.school.phoneshop.entity.Brand;
import com.piseth.java.school.phoneshop.exception.ResourceNotFoundException;
import com.piseth.java.school.phoneshop.repository.BrandRepository;
import com.piseth.java.school.phoneshop.service.BrandService;
import com.piseth.java.school.phoneshop.service.util.pageUtil;
import com.piseth.java.school.phoneshop.spec.BrandFilter;
import com.piseth.java.school.phoneshop.spec.BrandSpec;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {

	@Autowired
	private final BrandRepository brandRepository;

	@Override
	public Brand create(Brand brand) {
		return brandRepository.save(brand);
	}

	@Override
	public Brand getById(Integer id) {
		return brandRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Brand", id));
	}

	@Override
	public Brand update(Integer id, Brand brandUpdate) {
		Brand brand = getById(id);
		brand.setName(brandUpdate.getName()); // @TODO improve update
		return brandRepository.save(brand);
	}

//	@Override
//	public List<Brand> getBrands() {
//		return brandRepository.findAll();
//	}
//
	@Override
	public List<Brand> getBrands(String name) {
//		return brandRepository.findByNameLike("%"+name+"%");
		return brandRepository.findByNameContaining(name);
	}

	/*
	@Override
	public List<Brand> getBrands(Map<String, String> params) {
		BrandFilter brandFilter = new BrandFilter();
		
		if(params.containsKey("name")) {
			String name = params.get("name");
			brandFilter.setName(name);
		}
		
		if(params.containsKey("id")) {
			String id = params.get("id");
			brandFilter.setId(Integer.parseInt(id));
		}
		
		BrandSpec brandSpec = new BrandSpec(brandFilter);
		
		
		return brandRepository.findAll(brandSpec);
	}
	*/
	
	@Override
	public Page<Brand> getBrands(Map<String, String> params) {
		BrandFilter brandFilter = new BrandFilter();
		
		if(params.containsKey("name")) {
			String name = params.get("name");
			brandFilter.setName(name);
		}
		
		if(params.containsKey("id")) {
			String id = params.get("id");
			brandFilter.setId(Integer.parseInt(id));
		}
		
		int pageLimit =pageUtil.DEFAULT_PAGE_LIMIT;
		if(params.containsKey(pageUtil.PAGE_LIMIT)) {
			pageLimit = Integer.parseInt(params.get(pageUtil.PAGE_LIMIT));
		}
		
		int pageNumber =pageUtil.DEFAULT_PAGE_NUMBER;
		if(params.containsKey(pageUtil.PAGE_NUMBER)) {
			pageNumber = Integer.parseInt(params.get(pageUtil.PAGE_NUMBER));
		}
		
		BrandSpec brandSpec = new BrandSpec(brandFilter);
		
		Pageable pageable = pageUtil.getPageable(pageNumber, pageLimit);
		
		Page<Brand> page = brandRepository.findAll(brandSpec,pageable);
		return page;
	}

}
