package com.training.booking;
import org.springframework.data.jpa.repository.*;import org.springframework.data.repository.query.Param;import java.time.*;import java.util.*;
public interface AppointmentRepository extends JpaRepository<Appointment,Long>{
 @Query("select count(a)>0 from Appointment a where a.providerId=:p and a.status=com.training.booking.Appointment$Status.BOOKED and a.startAt<:e and a.endAt>:s and (:x is null or a.id<>:x)")
 boolean conflict(@Param("p") Long p,@Param("s") Instant s,@Param("e") Instant e,@Param("x") Long exclude);
 List<Appointment> findByCustomerIdOrderByStartAtDesc(Long customerId);
}
