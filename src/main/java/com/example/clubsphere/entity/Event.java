package com.example.clubsphere.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "events")
@Data
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String EventName;

    private Integer targetParticipants;   // ✅ Changed to Integer

    private String description;
    private String venue;
    private String contactInfo;

    private LocalDateTime eventDate;
}