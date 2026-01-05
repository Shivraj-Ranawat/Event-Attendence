package com.attendance.repository;

import jdk.jfr.Event;
import org.springframework.stereotype.Repository;

@Repository
public interface EventRepository extends jpaRepository<Event,Long> {
}
