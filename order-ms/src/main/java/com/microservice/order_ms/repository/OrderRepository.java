package com.microservice.order_ms.repository;

import com.microservice.order_ms.model.entity.Order;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends CrudRepository<Order, Long> {

    @Query("select o from Order o left join fetch o.details where o.id = :id")
    Optional<Order> findByIdWithDetails(Long id);

    @Query("select distinct o from Order o left join fetch o.details order by o.fechaRegistro desc")
    List<Order> findAllWithDetails();

    List<Order> findByUserIdOrderByFechaRegistroDesc(Long userId);
}
