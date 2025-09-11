package com.microservice.order_ms.repository;

import com.microservice.order_ms.model.entity.OrderDetail;
import org.springframework.data.repository.CrudRepository;

public interface OrderDetailRepository extends CrudRepository<OrderDetail, Long> {
}
