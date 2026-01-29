package com.emergentvillage.action;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents the intention returned by the LLM.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NpcAction {
    private ActionType action;
    private String target; // e.g., "WOOD", "NPC_ID", "SELF"
    private String reason; // The internal reasoning of the NPC
}
