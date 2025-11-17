package com.ptit.repository;


import com.ptit.entity.SanEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface FieldRepository  {
    SanEntity findById(Long id);
    List<SanEntity> findAll();
    void updateStatus(Long id, String status);
}
