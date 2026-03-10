package com.eventostec.api.application.service;

import com.eventostec.api.adapter.outbound.storage.ImageUploaderPort;
import com.eventostec.api.application.usecases.AddressUseCases;
import com.eventostec.api.application.usecases.CouponUseCases;
import com.eventostec.api.application.usecases.EventUseCases;
import com.eventostec.api.domain.address.Address;
import com.eventostec.api.domain.coupon.Coupon;
import com.eventostec.api.domain.event.*;
import com.eventostec.api.mappers.EventMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EventServiceImpl implements EventUseCases {

    private final AddressUseCases addressUseCases;
    private final CouponUseCases couponUseCases;
    private final EventRepository eventRepository;
    private final ImageUploaderPort imageUploaderPort;

    @Autowired
    private EventMapper eventMapper;

    @Value("${admin.key}")
    private String adminKey;

    public EventServiceImpl(AddressUseCases addressUseCases, CouponUseCases couponUseCases, EventRepository eventRepository, ImageUploaderPort imageUploaderPort) {
        this.addressUseCases = addressUseCases;
        this.couponUseCases = couponUseCases;
        this.eventRepository = eventRepository;
        this.imageUploaderPort = imageUploaderPort;
    }

    public Event createEvent(EventRequestDTO data) {
        String imgUrl = "";

        if (data.image() != null) {
            imgUrl = imageUploaderPort.uploadImage(data.image());
        }
        Event newEvent = eventMapper.dtoToDomain(data, imgUrl);
        eventRepository.save(newEvent);

        if (Boolean.FALSE.equals(data.remote())) {
            this.addressUseCases.createAddress(data, newEvent);
        }

        return newEvent;
    }

    public List<EventResponseDTO> getUpcomingEvents(int page, int size) {
        Page<EventAddressProjection> eventsPage = this.eventRepository.findUpcomingEvents(page, size);
        return eventsPage.map(event -> new EventResponseDTO(
                        event.getId(),
                        event.getTitle(),
                        event.getDescription(),
                        event.getDate(),
                        event.getCity() != null ? event.getCity() : "",
                        event.getUf() != null ? event.getUf() : "",
                        event.getRemote(),
                        event.getEventUrl(),
                        event.getImgUrl())
                )
                .stream().toList();
    }

    public EventDetailsDTO getEventDetails(UUID eventId) {
        Event event = this.eventRepository.findById(eventId)
                .orElseThrow(() -> new IllegalArgumentException("Event not found"));
        Optional<Address> address = addressUseCases.findByEventId(eventId);
        List<Coupon> coupons = couponUseCases.consultCoupons(eventId, new Date());
        return eventMapper.domainToDetailsDto(event, address, coupons);
    }

    public void deleteEvent(UUID eventId, String adminKey){
        if(adminKey == null || !adminKey.equals(this.adminKey)){
            throw new IllegalArgumentException("Invalid admin key");
        }
        this.eventRepository.deleteById(eventId);
    }

    public List<EventResponseDTO> searchEvents(String title){
        title = (title != null) ? title : "";

        List<EventAddressProjection> eventsList = this.eventRepository.findEventsByTitle(title);
        return eventsList.stream().map(event -> new EventResponseDTO(
                        event.getId(),
                        event.getTitle(),
                        event.getDescription(),
                        event.getDate(),
                        event.getCity() != null ? event.getCity() : "",
                        event.getUf() != null ? event.getUf() : "",
                        event.getRemote(),
                        event.getEventUrl(),
                        event.getImgUrl())
                )
                .toList();
    }

    public List<EventResponseDTO> getFilteredEvents(int page, int size, String city, String uf, Date startDate, Date endDate){
        city = (city != null) ? city : "";
        uf = (uf != null) ? uf : "";
        startDate = (startDate != null) ? startDate : new Date(0);
        endDate = (endDate != null) ? endDate : new Date();

        Page<EventAddressProjection> eventsPage = this.eventRepository.findFilteredEvents(city, uf, startDate, endDate, page, size);
        return eventsPage.map(event -> new EventResponseDTO(
                        event.getId(),
                        event.getTitle(),
                        event.getDescription(),
                        event.getDate(),
                        event.getCity() != null ? event.getCity() : "",
                        event.getUf() != null ? event.getUf() : "",
                        event.getRemote(),
                        event.getEventUrl(),
                        event.getImgUrl())
                )
                .stream().toList();
    }

}
