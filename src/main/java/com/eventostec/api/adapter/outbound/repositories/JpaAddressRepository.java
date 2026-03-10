package com.eventostec.api.adapter.outbound.repositories;

import com.eventostec.api.adapter.outbound.entities.JpaAddressEntity;
import com.eventostec.api.domain.address.Address;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface JpaAddressRepository extends JpaRepository <JpaAddressEntity, UUID> {

    Optional<Address> findByEventId(UUID eventId);

}
