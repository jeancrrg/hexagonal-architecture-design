package com.eventostec.api.mappers;

import com.eventostec.api.adapter.outbound.entities.JpaEventEntity;
import com.eventostec.api.domain.address.Address;
import com.eventostec.api.domain.coupon.Coupon;
import com.eventostec.api.domain.event.Event;
import com.eventostec.api.domain.event.EventDetailsDTO;
import com.eventostec.api.domain.event.EventRequestDTO;
import org.mapstruct.*;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EventMapper {

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(source = "dto.title", target = "title"),
            @Mapping(source = "dto.description", target = "description"),
            @Mapping(source = "imgUrl", target = "imgUrl"),
            @Mapping(source = "dto.eventUrl", target = "eventUrl"),
            @Mapping(source = "dto.date", target = "date", qualifiedByName = "epochToDate"),
            @Mapping(source = "dto.remote", target = "remote"),
    })
    Event dtoToDomain(EventRequestDTO dto, String imgUrl);

    Event jpaToDomain(JpaEventEntity jpa);

    @Named("epochToDate")
    default Date epochToDate(Long timestamp) {
        return timestamp != null ? new Date(timestamp) : null;
    }

    default EventDetailsDTO domainToDetailsDto(Event event, Optional<Address> address, List<Coupon> coupons) {
        final String city = address.map(Address::getCity).orElse("");
        final String uf = address.map(Address::getUf).orElse("");
        final List<EventDetailsDTO.CouponDTO> couponDTOs = coupons.stream()
                .map(coupon -> new EventDetailsDTO.CouponDTO(
                        coupon.getCode(),
                        coupon.getDiscount(),
                        coupon.getValid()))
                .collect(Collectors.toList());

        return new EventDetailsDTO(
                event.getId(),
                event.getTitle(),
                event.getDescription(),
                event.getDate(),
                city,
                uf,
                event.getImgUrl(),
                event.getEventUrl(),
                couponDTOs);
    }

}
