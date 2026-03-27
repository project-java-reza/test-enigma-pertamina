package com.enigma.testpertamina.springboot.dao;

import com.enigma.testpertamina.springboot.entity.master.Position;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class PositionDAO {

    @PersistenceContext
    private final EntityManager entityManager;

    /**
     * Get all active positions using HQL
     * HQL: FROM Position p WHERE p.isDelete = 0
     */
    public List<Position> getList() {
        String hql = "FROM Position p WHERE p.isDelete = 0";

        return entityManager.createQuery(hql, Position.class)
                .getResultList();
    }

    /**
     * Get position by ID using HQL
     * HQL: FROM Position p WHERE p.id = :id AND p.isDelete = 0
     */
    public Position getById(Integer id) {
        String hql = "FROM Position p WHERE p.id = :id AND p.isDelete = 0";

        return entityManager.createQuery(hql, Position.class)
                .setParameter("id", id)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    /**
     * Get max ID using HQL
     * HQL: SELECT MAX(p.id) FROM Position p
     */
    public Integer getMaxId() {
        String hql = "SELECT MAX(p.id) FROM Position p";

        Integer maxId = entityManager.createQuery(hql, Integer.class)
                .getSingleResult();

        return maxId != null ? maxId : 0;
    }

    /**
     * Check if code exists using HQL
     * HQL: SELECT COUNT(p) FROM Position p WHERE p.code = :code AND p.isDelete = 0
     */
    public boolean existsByCode(String code) {
        String hql = "SELECT COUNT(p) FROM Position p WHERE p.code = :code AND p.isDelete = 0";

        Long count = entityManager.createQuery(hql, Long.class)
                .setParameter("code", code)
                .getSingleResult();

        return count > 0;
    }

    /**
     * Check if code exists excluding specific ID using HQL
     * HQL: SELECT COUNT(p) FROM Position p WHERE p.code = :code AND p.id != :id AND p.isDelete = 0
     */
    public boolean existsByCodeAndIdNot(String code, Integer id) {
        String hql = "SELECT COUNT(p) FROM Position p WHERE p.code = :code AND p.id != :id AND p.isDelete = 0";

        Long count = entityManager.createQuery(hql, Long.class)
                .setParameter("code", code)
                .setParameter("id", id)
                .getSingleResult();

        return count > 0;
    }

    /**
     * Insert new position using HQL INSERT
     * HQL: INSERT INTO Position (code, name, isDelete) VALUES (:code, :name, :isDelete)
     */
    @Transactional
    public Position insert(Position position) {
        String hql = """
            INSERT INTO Position (code, name, isDelete)
            VALUES (:code, :name, :isDelete)
        """;

        entityManager.createQuery(hql)
                .setParameter("code", position.getCode())
                .setParameter("name", position.getName())
                .setParameter("isDelete", position.getIsDelete())
                .executeUpdate();

        // Get the inserted entity by finding max ID
        Integer newId = getMaxId();
        return getById(newId);
    }

    /**
     * Update position using HQL UPDATE
     * HQL: UPDATE Position p SET p.code = :code, p.name = :name WHERE p.id = :id
     */
    @Transactional
    public Position update(Position position) {
        String hql = """
            UPDATE Position p
            SET p.code = :code,
                p.name = :name
            WHERE p.id = :id
        """;

        entityManager.createQuery(hql)
                .setParameter("code", position.getCode())
                .setParameter("name", position.getName())
                .setParameter("id", position.getId())
                .executeUpdate();

        // Return updated entity
        return getById(position.getId());
    }

    /**
     * Soft delete using HQL UPDATE
     * HQL: UPDATE Position p SET p.isDelete = 1 WHERE p.id = :id
     */
    @Transactional
    public void delete(Integer id) {
        String hql = "UPDATE Position p SET p.isDelete = 1 WHERE p.id = :id";

        entityManager.createQuery(hql)
                .setParameter("id", id)
                .executeUpdate();
    }

}
