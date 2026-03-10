package com.eventostec.api.application.usecases;

import com.eventostec.api.domain.address.Address;
import com.eventostec.api.domain.event.Event;
import com.eventostec.api.domain.event.EventRequestDTO;

import java.util.Optional;
import java.util.UUID;

public interface AddressUseCases {

    Address createAddress(EventRequestDTO data, Event event);

    Optional<Address> findByEventId(UUID eventId);

}
