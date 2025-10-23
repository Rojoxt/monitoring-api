package com.test.monitoreo.infrastructure.adapter.in.web.mapper;

import com.test.monitoreo.infrastructure.adapter.in.web.dto.MonitorRequest;
import com.test.monitoreo.model.Monitor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MonitorMapper {

    @Mapping(target = "name")
    @Mapping(target = "moduleId",expression = "java(Integer.parseInt(request.moduleId()))")
    Monitor toDomain(MonitorRequest request);
}