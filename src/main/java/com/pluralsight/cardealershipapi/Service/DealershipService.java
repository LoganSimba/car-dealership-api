package com.pluralsight.cardealershipapi.Service;

import com.pluralsight.cardealershipapi.Model.Dealership;
import com.pluralsight.cardealershipapi.Repository.DealershipRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DealershipService {

    private final DealershipRepository dealershipRepository;

    public DealershipService(DealershipRepository dealershipRepository) {
        this.dealershipRepository = dealershipRepository;
    }

    //methid to get all cars int the dealership
    public List<Dealership> getAll() {
        return dealershipRepository.findAll();
    }

    //method to get by id
    public Dealership getById(Integer id) {
        return dealershipRepository.findById(id).orElse(null);
    }

    //method to add
    public Dealership add(Dealership dealership) {
        return dealershipRepository.save(dealership);
    }

    public void delete(Integer id) {
        dealershipRepository.deleteById(id);
    }
}


