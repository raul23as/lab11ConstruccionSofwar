package com.tecsup.petclinic.repositories;

import com.tecsup.petclinic.entities.Type;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TypeRepository extends JpaRepository<Type, Integer> {

    List<Type> findByName(String name);

    List<Type> findByActive(Boolean active);

    List<Type> findBySizeCategory(String sizeCategory);

    @Override
    List<Type> findAll();
}
