package com.eventostec.api.adapter.outbound.repositories;

import com.eventostec.api.adapter.outbound.entities.JpaAddressEntity;
import com.eventostec.api.domain.address.Address;
import com.eventostec.api.domain.address.AddressRepository;
import com.eventostec.api.mappers.AddressMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class AddressRepositoryImpl implements AddressRepository {

    private final JpaAddressRepository jpaAddressRepository;

    public AddressRepositoryImpl(JpaAddressRepository jpaAddressRepository) {
        this.jpaAddressRepository = jpaAddressRepository;
    }

    @Autowired
    private AddressMapper addressMapper;

    public Address save(Address address) {
        final JpaAddressEntity jpaAddressEntitySave = jpaAddressRepository.save(new JpaAddressEntity(address));
        return addressMapper.jpaToDomain(jpaAddressEntitySave);
    }

    public Optional<Address> findByEventId(UUID eventId) {
        return jpaAddressRepository.findByEventId(eventId);
    }

}
