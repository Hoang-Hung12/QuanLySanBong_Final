package com.ptit.service.Impl;

import com.ptit.entity.SanEntity;
import com.ptit.model.dto.FieldDTO;
import com.ptit.repository.FieldRepository;
import com.ptit.repository.Impl.FieldRepositoryImpl;
import com.ptit.service.FieldService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FieldServiceImpl implements FieldService {

    @Autowired
    private FieldRepositoryImpl fieldRepositoryImpl;

    @Autowired
    private ModelMapper modelMapper;


    @Override
    public FieldDTO findById(Long id) {
        return null;
    }

    @Override
    public FieldDTO updateNewStatus(String status, String id) {
        SanEntity sanEntity = fieldRepositoryImpl.findById(Long.parseLong(id));
        sanEntity.setTrangThai(status);
        fieldRepositoryImpl.updateStatus(Long.parseLong(id),status);
        return modelMapper.map(sanEntity, FieldDTO.class);
    }

    @Override
    public List<FieldDTO> findAll() {
        List<FieldDTO> liFieldDTO= new ArrayList<>();
        List<SanEntity> sanEntities = fieldRepositoryImpl.findAll();
        for(SanEntity sanEntity : sanEntities){
            FieldDTO fieldDTO = modelMapper.map(sanEntity, FieldDTO.class);
            liFieldDTO.add(fieldDTO);
        }
        return liFieldDTO;
    }
}
