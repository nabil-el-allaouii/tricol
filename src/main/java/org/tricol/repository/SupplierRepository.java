package org.tricol.repository;


import org.tricol.model.Supplier;

import java.util.List;
import java.util.Optional;

public interface SupplierRepository{
    List<Supplier> findAll();
    Supplier findById(Long id);
    void save(Supplier supplier);
    void update(Supplier supplier);
    void delete(Long id);
    long count();
    void test();
}
