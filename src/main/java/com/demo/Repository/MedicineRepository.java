package com.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.demo.model.Medicine;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {
	List<Medicine> findByNameContainingIgnoreCaseOrBrandContainingIgnoreCase(
	        String name, String brand);



}
