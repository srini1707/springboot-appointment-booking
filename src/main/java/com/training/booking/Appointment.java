package com.training.booking;
import jakarta.persistence.*;import java.time.*;
@Entity @Table(indexes=@Index(columnList="providerId,startAt,endAt"))
public class Appointment{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public Long providerId,customerId;public Instant startAt,endAt;
 @Enumerated(EnumType.STRING) public Status status=Status.BOOKED;@Version public Long version;
 protected Appointment(){} public Appointment(Long p,Long c,Instant s,Instant e){providerId=p;customerId=c;startAt=s;endAt=e;}
 public enum Status{BOOKED,CANCELLED,COMPLETED}
}
