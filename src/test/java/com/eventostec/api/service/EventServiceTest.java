package com.eventostec.api.service;

import com.eventostec.api.adapter.outbound.storage.ImageUploaderPort;
import com.eventostec.api.application.service.EventServiceImpl;
import com.eventostec.api.application.usecases.AddressUseCases;
import com.eventostec.api.application.usecases.CouponUseCases;
import com.eventostec.api.domain.event.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EventServiceTest {

    @InjectMocks
    private EventServiceImpl eventService;

    @Mock
    private AddressUseCases addressUseCases;

    @Mock
    private CouponUseCases couponUseCases;

    @Mock
    private EventRepository eventRepository;

    @Mock
    private ImageUploaderPort imageUploaderPort;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        eventService = new EventServiceImpl(addressUseCases, couponUseCases, eventRepository, imageUploaderPort);
    }

    @Test
    void test_shouldSaveEvent() {
        EventRequestDTO requestDTO = new EventRequestDTO("Evento Teste", "Descrição do evento", new Date().getTime(), "Cidade Teste", "UF", true, "https://evento.com", null);
        Event event = new Event();

        when(eventRepository.save(any(Event.class))).thenReturn(event);

        Event savedEvent = eventService.createEvent(requestDTO);

        assertNotNull(savedEvent);
        verify(eventRepository, times(1)).save(any(Event.class));
    }

    @Test
    void test_shouldReturnListOfEvents() {
        int page = 0;
        int size = 10;

        List<EventAddressProjection> events = List.of(mock(EventAddressProjection.class));
        Page<EventAddressProjection> eventsPage = new PageImpl<>(events);

        when(eventRepository.findUpcomingEvents(page, size)).thenReturn(eventsPage);

        List<EventResponseDTO> result = eventService.getUpcomingEvents(0, 10);

        assertFalse(result.isEmpty());
        verify(eventRepository, times(1)).findUpcomingEvents(page, size);
    }

    @Test
    void test_shouldReturnEventDetails() {
        UUID eventId = UUID.randomUUID();
        Event event = new Event();
        event.setId(eventId);
        event.setTitle("Teste de evento");
        event.setDescription("Descrição do evento");
        event.setDate(new Date());
        event.setEventUrl("https://evento.com");

        when(eventRepository.findById(eventId)).thenReturn(Optional.of(event));
        when(addressUseCases.findByEventId(eventId)).thenReturn(Optional.empty());
        when(couponUseCases.consultCoupons(eventId, new Date())).thenReturn(Collections.emptyList());

        EventDetailsDTO result = eventService.getEventDetails(eventId);

        assertNotNull(result);
        assertEquals(eventId, result.id());
        verify(eventRepository, times(1)).findById(eventId);
    }

    @Test
    void test_shouldDeleteEvent() {
        UUID eventId = UUID.randomUUID();
        Event event = new Event();
        event.setId(eventId);

        when(eventRepository.findById(eventId)).thenReturn(Optional.of(event));

        // Use a mesma chave de administrador configurada
        String adminKey = "test-admin-key";
        eventService.deleteEvent(eventId, adminKey);

        verify(eventRepository, times(1)).deleteById(eventId);
    }

    @Test
    void test_shouldReturnMatchingEvents() {
        String title = "Evento Teste";
        List<EventAddressProjection> events = List.of(mock(EventAddressProjection.class));

        when(eventRepository.findEventsByTitle(title)).thenReturn(events);

        List<EventResponseDTO> result = eventService.searchEvents(title);

        assertFalse(result.isEmpty());
        verify(eventRepository, times(1)).findEventsByTitle(title);
    }

    @Test
    void test_shouldReturnFilteredEvents() {
        int page = 0;
        int size = 10;

        List<EventAddressProjection> events = List.of(mock(EventAddressProjection.class));
        Page<EventAddressProjection> eventsPage = new PageImpl<>(events);

        when(eventRepository.findFilteredEvents(anyString(), anyString(), any(Date.class), any(Date.class), page, size)).thenReturn(eventsPage);

        List<EventResponseDTO> result = eventService.getFilteredEvents(0, 10, "Cidade Teste", "UF", new Date(), new Date());

        assertFalse(result.isEmpty());
        verify(eventRepository, times(1)).findFilteredEvents(anyString(), anyString(), any(Date.class), any(Date.class), page, size);
    }

}
