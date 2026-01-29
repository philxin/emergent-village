package com.emergentvillage.world;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

/**
 * Represents the global state of the world at a specific turn.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorldState {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer turnNumber;

    private Integer totalFood;

    private Integer totalWood;

    @Column(columnDefinition = "TEXT")
    private String latestEvent; // Player announcements or random world events

    private String description; // General state description for LLM context
}
