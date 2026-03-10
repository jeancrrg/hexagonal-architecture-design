package com.eventostec.api.adapter.outbound.repositories;

import com.eventostec.api.adapter.outbound.entities.JpaCouponEntity;
import com.eventostec.api.domain.coupon.Coupon;
import com.eventostec.api.domain.coupon.CouponRepository;
import com.eventostec.api.mappers.CouponMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Repository
public class CouponRepositoryImpl implements CouponRepository {

    private final JpaCouponRepository jpaCouponRepository;

    public CouponRepositoryImpl(JpaCouponRepository jpaCouponRepository) {
        this.jpaCouponRepository = jpaCouponRepository;
    }

    @Autowired
    private CouponMapper couponMapper;

    public Coupon save(Coupon coupon) {
        final JpaCouponEntity jpaCouponEntitySave = jpaCouponRepository.save(new JpaCouponEntity(coupon));
        return couponMapper.jpaToDomain(jpaCouponEntitySave);
    }

    public List<Coupon> findByEventIdAndValidAfter(UUID eventId, Date currentDate) {
        return jpaCouponRepository.findByEventIdAndValidAfter(eventId, currentDate);
    }

}
