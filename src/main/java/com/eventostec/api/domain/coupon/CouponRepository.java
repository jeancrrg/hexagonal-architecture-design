package com.eventostec.api.domain.coupon;

import java.util.Date;
import java.util.List;
import java.util.UUID;

public interface CouponRepository {

    Coupon save(Coupon coupon);

    List<Coupon> findByEventIdAndValidAfter(UUID eventId, Date currentDate);

}
