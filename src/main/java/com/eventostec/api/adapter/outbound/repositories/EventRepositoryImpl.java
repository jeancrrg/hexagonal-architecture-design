package com.eventostec.api.adapter.outbound.repositories;

import com.eventostec.api.adapter.outbound.entities.JpaEventEntity;
import com.eventostec.api.domain.event.Event;
import com.eventostec.api.domain.event.EventAddressProjection;
import com.eventostec.api.domain.event.EventRepository;
import com.eventostec.api.mappers.EventMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class EventRepositoryImpl implements EventRepository {

    @Autowired
    private EventMapper eventMapper;

    private final JpaEventRepository jpaEventRepository;

    public EventRepositoryImpl(JpaEventRepository jpaEventRepository) {
        this.jpaEventRepository = jpaEventRepository;
    }

    public Event save(Event event) {
        final JpaEventEntity jpaEventEntitySave = jpaEventRepository.save(new JpaEventEntity(event));
        return eventMapper.jpaToDomain(jpaEventEntitySave);
    }

    public Optional<Event> findById(UUID id) {
        Optional<JpaEventEntity> jpaEventEntity = jpaEventRepository.findById(id);
        return jpaEventEntity.map(eventMapper::jpaToDomain);
    }

    public void deleteById(UUID id) {
        jpaEventRepository.deleteById(id);
    }

    public Page<EventAddressProjection> findUpcomingEvents(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return jpaEventRepository.findUpcomingEvents(new Date(), pageable);
    }

    public Page<EventAddressProjection> findFilteredEvents(String city, String uf, Date startDate, Date endDate, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return jpaEventRepository.findFilteredEvents(city, uf, startDate, endDate, pageable);
    }

    public List<EventAddressProjection> findEventsByTitle(String title) {
        return jpaEventRepository.findEventsByTitle(title);
    }

}
