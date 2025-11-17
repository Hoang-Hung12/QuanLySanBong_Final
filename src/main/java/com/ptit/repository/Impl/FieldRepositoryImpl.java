package com.ptit.repository.Impl;

import com.ptit.entity.SanEntity;
import com.ptit.repository.FieldRepository;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.Transactional;
import java.util.List;

@Repository
public class FieldRepositoryImpl implements FieldRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public SanEntity findById(Long id) {
        String sql = "SELECT * FROM san s WHERE s.ma_san ="+id;
        Query query = entityManager.createNativeQuery(sql, SanEntity.class);
        return (SanEntity)query.getSingleResult();
    }

    @Override
    public List<SanEntity> findAll() {
        String sql = "SELECT * FROM san s ";
        Query query = entityManager.createNativeQuery(sql, SanEntity.class);
        return query.getResultList();
    }

    @Override
    @Transactional
    public void updateStatus(Long id, String status) {
        String sql = "UPDATE san SET trang_thai = ? WHERE ma_san = ?";
        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, status);
        query.setParameter(2, id);
        query.executeUpdate();
    }


}
