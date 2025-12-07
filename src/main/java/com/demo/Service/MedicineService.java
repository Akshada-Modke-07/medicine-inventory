package com.demo.Service;

import java.util.List;

import com.demo.model.Medicine;


public interface MedicineService {
	
    void saveMedicine(Medicine medicine);
    List<Medicine> getAllMedicines();
    Medicine getMedicineById(Long id);
    void deleteMedicine(Long id);
	
     List<Medicine> searchMedicines(String keyword) ;
       
	

}
