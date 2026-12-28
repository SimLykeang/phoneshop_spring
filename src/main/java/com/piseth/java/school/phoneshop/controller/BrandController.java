package com.piseth.java.school.phoneshop.controller;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.piseth.java.school.phoneshop.dto.BrandDTO;
import com.piseth.java.school.phoneshop.dto.PageDTO;
import com.piseth.java.school.phoneshop.entity.Brand;
import com.piseth.java.school.phoneshop.mapper.BrandMapper;
import com.piseth.java.school.phoneshop.service.BrandService;
import com.piseth.java.school.phoneshop.service.util.Mapper;

@RestController
@RequestMapping("brands")
public class BrandController {
	
	@Autowired
	private BrandService brandService;
	
	@RequestMapping(method = RequestMethod.POST)
	public ResponseEntity<?> create(@RequestBody BrandDTO brandDTO) {
		Brand brand = BrandMapper.INSTANCE.toBrand(brandDTO);
		brand = brandService.create(brand);
		return ResponseEntity.ok(BrandMapper.INSTANCE.toBrandDTO(brand));
	}
	
	@GetMapping("{id}")
	public ResponseEntity<?> getOneBrand(@PathVariable("id") Integer brandId){
		Brand brand = brandService.getById(brandId);
		return ResponseEntity.ok(BrandMapper.INSTANCE.toBrandDTO(brand));
	}
	
	@PutMapping("{id}")
	public ResponseEntity<?> update(@PathVariable("id") Integer brandId, @RequestBody BrandDTO brandDTO){
		Brand brand = BrandMapper.INSTANCE.toBrand(brandDTO);
		Brand updatedBrand = brandService.update(brandId, brand);
		return ResponseEntity.ok(BrandMapper.INSTANCE.toBrandDTO(updatedBrand));
	}
	
	@GetMapping
	public ResponseEntity<?> getBrands(@RequestParam Map<String, String> params){
		Page<Brand> page = brandService.getBrands(params);
		PageDTO pageDTO = new PageDTO(page);
		/*
		List<BrandDTO> list = brandService.getBrands(params)
			.stream()
			.map(brand -> BrandMapper.INSTANCE.toBrandDTO(brand))
			.collect(Collectors.toList());
		*/
		return ResponseEntity.ok(pageDTO);
	}
	
//	@GetMapping("filter")
//	public ResponseEntity<?> getBrands(@RequestParam("name") String name){
//		List<BrandDTO> list = brandService.getBrands(name)
//			.stream()
//			.map(brand -> BrandMapper.INSTANCE.toBrandDTO(brand))
//			.collect(Collectors.toList());
//		return ResponseEntity.ok(list);
//	}
}


// Controller mean API end point
// @RestController => *Tells Spring that this class handles REST API requests and returns response data.
// @RequestMapping("brands") => *Defines the common URL for this controller.

//***** This is Dependency Injection ******.
// 	@Autowired
//  private BrandService brandService;

// @RequestBody BrandDTO brandDTO => This tells Spring to receive JSON data from the request body and convert it into a Java BrandDTO object.
// Mapper.toBrand(brandDTO) => Converts the DTO object into an Entity object.
// brandService.create(brand) => Sends the Brand entity to the service layer to save it.
// ResponseEntity.ok(...) => Returns an HTTP response with status 200 OK and the converted DTO as the response body.






