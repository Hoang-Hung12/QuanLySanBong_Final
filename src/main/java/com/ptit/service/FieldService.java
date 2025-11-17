package com.ptit.service;

import com.ptit.model.dto.FieldDTO;
import org.springframework.stereotype.Service;

import java.util.List;


public interface FieldService {
     FieldDTO findById(Long id);
     FieldDTO updateNewStatus(String status, String id);
     List<FieldDTO> findAll();
}
