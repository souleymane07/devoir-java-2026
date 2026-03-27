package com.groupeisi.company.repository;

import com.groupeisi.company.entity.Produits;
import com.groupeisi.company.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProduitsRepository extends JpaRepository<Produits, Long> {

    Optional<Produits> findByRef(String ref);

    boolean existsByRef(String ref);

    List<Produits> findByUser(UserAccount user);

    List<Produits> findByUserId(Long userId);
}