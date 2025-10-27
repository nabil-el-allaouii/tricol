package org.tricol.service;


import org.tricol.model.Supplier;

import java.util.List;

public interface SupplierService {
    List<Supplier> findAll();
    Supplier findById(Long id);
    void save(Supplier supplier);
    void update(Long id, Supplier supplier);
    void delete(Long id);
    long count();
    void testing();

}
