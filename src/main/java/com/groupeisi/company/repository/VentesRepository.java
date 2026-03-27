package com.groupeisi.company.repository;

import com.groupeisi.company.entity.Ventes;
import com.groupeisi.company.entity.Produits;
import com.groupeisi.company.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface VentesRepository extends JpaRepository<Ventes, Long> {

    List<Ventes> findByUser(UserAccount user);

    List<Ventes> findByUserId(Long userId);

    List<Ventes> findByProductId(Long productId);

    List<Ventes> findByDatePBetween(Date startDate, Date endDate);
}