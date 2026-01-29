package com.emergentvillage.npc;

import com.emergentvillage.world.WorldState;
import lombok.Builder;
import lombok.Data;

/**
 * The snapshot of information provided to the LLM for decision making.
 */
@Data
@Builder
public class NpcContext {
    private Npc npc;
    private WorldState worldState;
    // We could add other visible NPCs or nearby resources later
}
