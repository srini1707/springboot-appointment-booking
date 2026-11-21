package com.training.booking;
import jakarta.validation.Valid;import org.springframework.web.bind.annotation.*;import org.springframework.http.*;
@RestController @RequestMapping("/api/v1/appointments") public class BookingController{
 private final BookingService s;public BookingController(BookingService s){this.s=s;}
 @PostMapping public ResponseEntity<Appointment> book(@Valid @RequestBody BookingRequest r){return ResponseEntity.status(201).body(s.book(r));}
 @GetMapping public java.util.List<Appointment> customer(@RequestParam long customerId){return s.customer(customerId);}
 @PostMapping("/{id}/cancel") public Appointment cancel(@PathVariable long id){return s.cancel(id);}
 @PutMapping("/{id}/reschedule") public Appointment move(@PathVariable long id,@Valid @RequestBody BookingRequest r){return s.move(id,r);}
}
