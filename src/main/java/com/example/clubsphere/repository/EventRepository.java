package com.example.clubsphere.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.example.clubsphere.entity.Event;

public interface EventRepository extends JpaRepository<Event, Long> {
}