package com.eventostec.api.mappers;

import com.eventostec.api.adapter.outbound.entities.JpaCouponEntity;
import com.eventostec.api.domain.coupon.Coupon;
import com.eventostec.api.domain.coupon.CouponRequestDTO;
import com.eventostec.api.domain.event.Event;
import org.mapstruct.*;

import java.util.Date;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CouponMapper {

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(source = "dto.code", target = "code"),
            @Mapping(source = "dto.discount", target = "discount"),
            @Mapping(source = "dto.valid", target = "valid", qualifiedByName = "epochToDate"),
            @Mapping(source = "event", target = "event")
    })
    Coupon dtoToDomain(CouponRequestDTO dto, Event event);

    @Named("epochToDate")
    default Date epochToDate(Long timestamp) {
        return timestamp != null ? new Date(timestamp) : null;
    }

    Coupon jpaToDomain(JpaCouponEntity jpa);

}
