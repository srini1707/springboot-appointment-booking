package com.training.booking;
import org.springframework.stereotype.*;import org.springframework.transaction.annotation.*;import java.time.*;import java.util.*;
@Service public class BookingService{
 private final AppointmentRepository r;public BookingService(AppointmentRepository r){this.r=r;}
 private void validate(BookingRequest x){if(!x.startAt().isAfter(Instant.now())||!x.endAt().isAfter(x.startAt())||x.endAt().isAfter(x.startAt().plusSeconds(14400)))throw new IllegalArgumentException("Booking must be future-dated and no longer than four hours");}
 @Transactional public Appointment book(BookingRequest x){validate(x);if(r.conflict(x.providerId(),x.startAt(),x.endAt(),null))throw new IllegalStateException("Provider time slot is already booked");return r.save(new Appointment(x.providerId(),x.customerId(),x.startAt(),x.endAt()));}
 @Transactional(readOnly=true) public List<Appointment> customer(long id){return r.findByCustomerIdOrderByStartAtDesc(id);}
 @Transactional public Appointment cancel(long id){var a=get(id);if(a.status!=Appointment.Status.BOOKED)throw new IllegalStateException("Only booked appointments can be cancelled");a.status=Appointment.Status.CANCELLED;return a;}
 @Transactional public Appointment move(long id,BookingRequest x){var a=get(id);validate(x);if(r.conflict(a.providerId,x.startAt(),x.endAt(),id))throw new IllegalStateException("New slot conflicts");a.startAt=x.startAt();a.endAt=x.endAt();return a;}
 private Appointment get(long id){return r.findById(id).orElseThrow(()->new IllegalArgumentException("Appointment not found"));}
}
