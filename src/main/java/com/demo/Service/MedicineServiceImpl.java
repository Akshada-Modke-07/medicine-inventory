package com.demo.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Repository.MedicineRepository;
import com.demo.model.Medicine;


@Service
public class MedicineServiceImpl implements MedicineService {

    @Autowired
    private MedicineRepository repo;

    @Override
    public void saveMedicine(Medicine medicine) {
        repo.save(medicine);
    }

    @Override
    public List<Medicine> getAllMedicines() {
        return repo.findAll();
    }

    @Override
    public Medicine getMedicineById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void deleteMedicine(Long id) {
        repo.deleteById(id);
    }

	@Override
	public List<Medicine> searchMedicines(String keyword) {
		  return repo.findByNameContainingIgnoreCaseOrBrandContainingIgnoreCase(
		                    keyword, keyword);
	}
}
