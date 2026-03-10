package com.eventostec.api.adapter.inbound.controller;

import com.eventostec.api.application.usecases.CouponUseCases;
import com.eventostec.api.domain.coupon.Coupon;
import com.eventostec.api.domain.coupon.CouponRequestDTO;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/coupon")
@AllArgsConstructor
public class CouponController {

    private final CouponUseCases couponUseCases;

    @PostMapping("/event/{eventId}")
    public ResponseEntity<Coupon> addCouponsToEvent(@PathVariable UUID eventId, @RequestBody CouponRequestDTO data) {
        Coupon coupons = couponUseCases.addCouponToEvent(eventId, data);
        return ResponseEntity.ok(coupons);
    }
}
