package com.example.habilitations.repository;

import com.example.habilitations.entity.UserEntity;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class UserRepository {

    @PersistenceContext(unitName = "myPU")
    private EntityManager em;

    public List<UserEntity> findAll() {
        return em.createQuery("SELECT u FROM UserEntity u", UserEntity.class)
                .getResultList();
    }

    public UserEntity findById(Long id) {
        return em.find(UserEntity.class, id);
    }

    public UserEntity findByUsername(String username) {
        List<UserEntity> results = em.createQuery(
                "SELECT u FROM UserEntity u WHERE u.username = :username",
                UserEntity.class)
                .setParameter("username", username)
                .getResultList();

        return results.isEmpty() ? null : results.get(0);
    }

    public UserEntity findByEmail(String email) {
        List<UserEntity> results = em.createQuery(
                "SELECT u FROM UserEntity u WHERE u.email = :email",
                UserEntity.class)
                .setParameter("email", email)
                .getResultList();

        return results.isEmpty() ? null : results.get(0);
    }

    @Transactional
    public void save(UserEntity user) {
        em.persist(user);
    }

    @Transactional
    public UserEntity update(UserEntity user) {
        return em.merge(user);
    }
}