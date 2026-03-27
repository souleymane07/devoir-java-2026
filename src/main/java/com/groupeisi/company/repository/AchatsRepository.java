package com.groupeisi.company.repository;

import com.groupeisi.company.entity.Achats;
import com.groupeisi.company.entity.Produits;
import com.groupeisi.company.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface AchatsRepository extends JpaRepository<Achats, Long> {

    List<Achats> findByUser(UserAccount user);

    List<Achats> findByUserId(Long userId);

    List<Achats> findByProductId(Long productId);

    List<Achats> findByDatePBetween(Date startDate, Date endDate);
}