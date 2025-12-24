package org.cwa.oderservice.Repository;

import org.cwa.oderservice.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    // Une méthode pour trouver toutes les commandes d'un utilisateur précis
    List<Order> findByUserId(Long userId);
}