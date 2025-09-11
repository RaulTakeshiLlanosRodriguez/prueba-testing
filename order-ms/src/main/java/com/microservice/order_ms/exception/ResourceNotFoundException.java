package com.microservice.order_ms.exception;

import lombok.Getter;

@Getter
public class ResourceNotFoundException extends RuntimeException{

    private final String resourceName;
    private final Object resourceId;
    public ResourceNotFoundException(String resourceName, Object resourceId){
        super(resourceName + " con id: " + resourceId + " no existe");
        this.resourceName = resourceName;
        this.resourceId = resourceId;
    }
}
