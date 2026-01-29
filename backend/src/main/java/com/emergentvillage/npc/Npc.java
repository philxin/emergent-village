package com.emergentvillage.npc;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

/**
 * Represents an NPC in the simulation.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Npc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(columnDefinition = "TEXT")
    private String personality; // Description for LLM context

    // State Variables (Numeric)
    private Integer hunger; // 0-100, high is bad
    private Integer energy; // 0-100, low is bad
    private Integer gold;

    @Column(columnDefinition = "TEXT")
    private String memorySummary; // Compressed recent memory for LLM

    private String lastAction; // Most recent action type
    @Column(columnDefinition = "TEXT")
    private String lastReason; // Most recent reasoning

    private String currentLocation;
}
