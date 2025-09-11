package com.microservice.order_ms.mapper;

import com.microservice.order_ms.model.dto.OrderDetailDto;
import com.microservice.order_ms.model.dto.OrderDto;
import com.microservice.order_ms.model.dto.OrderRequestDto;
import com.microservice.order_ms.model.dto.OrderUpdateRequestDto;
import com.microservice.order_ms.model.entity.Order;
import com.microservice.order_ms.model.entity.OrderDetail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface OrderMapper {

    OrderMapper INSTANCE = Mappers.getMapper(OrderMapper.class);

    @Mapping(target = "details", source = "items")
    Order toEntity(OrderRequestDto requestDto);

    @Mapping(target = "details", source = "items")
    Order toEntity(OrderUpdateRequestDto requestDto);

    @Mapping(target = "items", source = "details")
    OrderDto ordertoOrderDto(Order order);

    @Mapping(target = "items", source = "details")
    List<OrderDto> orderstoOrderDtos(List<Order> orders);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "productId", source = "productId")
    @Mapping(target = "quantity", source = "quantity")
    @Mapping(target = "unitPrice", source = "unitPrice")
    OrderDetailDto toDto(OrderDetail detail);
}
