package com.piseth.java.school.phoneshop.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.piseth.java.school.phoneshop.entity.Brand;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Integer>{
//	List<Brand> findByNameLike(String name);
	List<Brand> findByNameContaining(String name);
}



// Repository mean database communication (save, select, update..)