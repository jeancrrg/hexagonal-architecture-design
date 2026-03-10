package com.eventostec.api.domain.address;

import com.eventostec.api.domain.event.Event;

import java.util.UUID;

public class Address {

    private UUID id;
    private String city;
    private String uf;
    private Event event;

    public Address() {

    }

    public Address(UUID id, String city, String uf) {
        this.id = id;
        this.city = city;
        this.uf = uf;
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

}
