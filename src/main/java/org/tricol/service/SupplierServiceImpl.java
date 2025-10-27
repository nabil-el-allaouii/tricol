package org.tricol.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tricol.model.Supplier;
import org.tricol.repository.SupplierRepository;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierServiceImpl implements SupplierService{


    @Autowired
    private SupplierRepository supplierRepository;

    @Override
    public List<Supplier> findAll() {
        return supplierRepository.findAll();
    }

    @Override
    public List<Supplier> findAllSortedByName() {
        return supplierRepository.findAllByOrderByCompanyNameAsc();
    }

    @Override
    public Optional<Supplier> findById(Long id) {
        return supplierRepository.findById(id);
    }

    @Override
    @Transactional
    public Supplier save(Supplier supplier) {
        if (supplier.getCompanyName() == null || supplier.getEmail() == null || supplier.getIce() == null) {
            throw new IllegalArgumentException("Company name, email, and ICE are required");
        }
        return supplierRepository.save(supplier);
    }

    @Override
    @Transactional
    public Supplier update(Long id, Supplier supplier) {
        if (!supplierRepository.existsById(id)) {
            throw new IllegalArgumentException("Supplier not found with id: " + id);
        }
        supplier.setId(id);
        return supplierRepository.save(supplier);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        supplierRepository.deleteById(id);
    }

    @Override
    public long count(){
        return supplierRepository.count();
    }

}
