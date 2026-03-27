package com.enigma.testpertamina.springboot.dao;

import com.enigma.testpertamina.springboot.entity.master.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class EmployeeDAO {

    @PersistenceContext
    private final EntityManager entityManager;

    /**
     * Get all employees with pagination using HQL
     * HQL: FROM Employee e WHERE e.isDelete = 0 ORDER BY e.{sortBy} {sortDir}
     */
    public Page<Employee> getListForPagination(int page, int size, String sortBy, String sortDir) {

        // Build order by clause dynamically
        String orderBy = "e." + sortBy + " " + sortDir.toUpperCase();

        // HQL to fetch data
        String hql = "FROM Employee e WHERE e.isDelete = 0 ORDER BY " + orderBy;

        List<Employee> data = entityManager.createQuery(hql, Employee.class)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();

        // HQL to count total records
        String countHql = "SELECT COUNT(e) FROM Employee e WHERE e.isDelete = 0";

        Long total = entityManager.createQuery(countHql, Long.class)
                .getSingleResult();

        Pageable pageable = PageRequest.of(page, size);

        return new PageImpl<>(data, pageable, total);
    }

    /**
     * Get employee by ID with JOIN FETCH to avoid lazy loading
     * HQL: SELECT e FROM Employee e JOIN FETCH e.position WHERE e.id = :id AND e.isDelete = 0
     */
    public Employee getById(Integer id) {
        String hql = """
            SELECT e FROM Employee e
            JOIN FETCH e.position
            WHERE e.id = :id AND e.isDelete = 0
        """;

        return entityManager.createQuery(hql, Employee.class)
                .setParameter("id", id)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    /**
     * Get max ID using HQL
     * HQL: SELECT MAX(e.id) FROM Employee e
     */
    public Integer getMaxId() {
        String hql = "SELECT MAX(e.id) FROM Employee e";

        Integer maxId = entityManager.createQuery(hql, Integer.class)
                .getSingleResult();

        return maxId != null ? maxId : 0;
    }

    /**
     * Check if ID Number exists using HQL
     * HQL: SELECT COUNT(e) FROM Employee e WHERE e.idNumber = :idNumber AND e.isDelete = 0
     */
    public boolean existsByIdNumber(String idNumber) {
        String hql = "SELECT COUNT(e) FROM Employee e WHERE e.idNumber = :idNumber AND e.isDelete = 0";

        Long count = entityManager.createQuery(hql, Long.class)
                .setParameter("idNumber", idNumber)
                .getSingleResult();

        return count > 0;
    }

    /**
     * Check if ID Number exists excluding specific ID using HQL
     * HQL: SELECT COUNT(e) FROM Employee e WHERE e.idNumber = :idNumber AND e.id != :id AND e.isDelete = 0
     */
    public boolean existsByIdNumberAndIdNot(String idNumber, Integer id) {
        String hql = "SELECT COUNT(e) FROM Employee e WHERE e.idNumber = :idNumber AND e.id != :id AND e.isDelete = 0";

        Long count = entityManager.createQuery(hql, Long.class)
                .setParameter("idNumber", idNumber)
                .setParameter("id", id)
                .getSingleResult();

        return count > 0;
    }

    /**
     * Insert new employee using HQL INSERT
     * HQL: INSERT INTO Employee (name, birthDate, position, idNumber, gender, isDelete)
     *      VALUES (:name, :birthDate, :position, :idNumber, :gender, :isDelete)
     */
    @Transactional
    public Employee insert(Employee employee) {
        String hql = """
            INSERT INTO Employee (name, birthDate, position, idNumber, gender, isDelete)
            VALUES (:name, :birthDate, :position, :idNumber, :gender, :isDelete)
        """;

        entityManager.createQuery(hql)
                .setParameter("name", employee.getName())
                .setParameter("birthDate", employee.getBirthDate())
                .setParameter("position", employee.getPosition())
                .setParameter("idNumber", employee.getIdNumber())
                .setParameter("gender", employee.getGender())
                .setParameter("isDelete", employee.getIsDelete())
                .executeUpdate();

        // Get the inserted entity by finding max ID
        Integer newId = getMaxId();
        return getById(newId);
    }

    /**
     * Update employee using HQL UPDATE
     * HQL: UPDATE Employee e
     *      SET e.name = :name,
     *          e.birthDate = :birthDate,
     *          e.position = :position,
     *          e.idNumber = :idNumber,
     *          e.gender = :gender
     *      WHERE e.id = :id
     */
    @Transactional
    public Employee update(Employee employee) {
        String hql = """
            UPDATE Employee e
            SET e.name = :name,
                e.birthDate = :birthDate,
                e.position = :position,
                e.idNumber = :idNumber,
                e.gender = :gender
            WHERE e.id = :id
        """;

        entityManager.createQuery(hql)
                .setParameter("name", employee.getName())
                .setParameter("birthDate", employee.getBirthDate())
                .setParameter("position", employee.getPosition())
                .setParameter("idNumber", employee.getIdNumber())
                .setParameter("gender", employee.getGender())
                .setParameter("id", employee.getId())
                .executeUpdate();

        // Return updated entity
        return getById(employee.getId());
    }

    /**
     * Soft delete using HQL UPDATE
     * HQL: UPDATE Employee e SET e.isDelete = 1 WHERE e.id = :id
     */
    @Transactional
    public void delete(Integer id) {
        String hql = "UPDATE Employee e SET e.isDelete = 1 WHERE e.id = :id";

        entityManager.createQuery(hql)
                .setParameter("id", id)
                .executeUpdate();
    }

}
