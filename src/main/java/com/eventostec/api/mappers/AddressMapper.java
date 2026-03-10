package com.eventostec.api.mappers;

import com.eventostec.api.adapter.outbound.entities.JpaAddressEntity;
import com.eventostec.api.domain.address.Address;
import com.eventostec.api.domain.event.Event;
import com.eventostec.api.domain.event.EventRequestDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AddressMapper {

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(source = "dto.city", target = "city"),
            @Mapping(source = "dto.state", target = "uf"),
            @Mapping(source = "event", target = "event")
    })
    Address dtoToDomain(EventRequestDTO dto, Event event);

    Address jpaToDomain(JpaAddressEntity jpa);

}
