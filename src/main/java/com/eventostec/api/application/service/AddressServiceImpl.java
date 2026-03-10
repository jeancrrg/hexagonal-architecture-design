package com.eventostec.api.application.service;

import com.eventostec.api.application.usecases.AddressUseCases;
import com.eventostec.api.domain.address.Address;
import com.eventostec.api.domain.address.AddressRepository;
import com.eventostec.api.domain.event.Event;
import com.eventostec.api.domain.event.EventRequestDTO;
import com.eventostec.api.mappers.AddressMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class AddressServiceImpl implements AddressUseCases {

    private final AddressRepository addressRepository;

    public AddressServiceImpl(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    @Autowired
    private AddressMapper addressMapper;

    public Address createAddress(EventRequestDTO data, Event event) {
        return addressRepository.save(addressMapper.dtoToDomain(data, event));
    }

    public Optional<Address> findByEventId(UUID eventId) {
        return addressRepository.findByEventId(eventId);
    }
}

