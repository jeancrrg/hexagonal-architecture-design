package com.eventostec.api.domain.address;

import java.util.Optional;
import java.util.UUID;

public interface AddressRepository {

    Address save(Address address);

    Optional<Address> findByEventId(UUID eventId);

}
