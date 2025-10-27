package org.tricol.service;


import org.springframework.stereotype.Service;
import org.tricol.model.Supplier;

import java.util.List;
import java.util.Optional;


@Service
public interface SupplierService {
    List<Supplier> findAll();
    List<Supplier> findAllSortedByName();
    Optional<Supplier> findById(Long id);
    Supplier save(Supplier supplier);
    Supplier update(Long id, Supplier supplier);
    void delete(Long id);
    long count();
}
