package com.emergentvillage.llm;

import com.emergentvillage.action.NpcAction;
import com.emergentvillage.npc.NpcContext;

/**
 * Interface for any LLM provider that makes decisions for NPCs.
 */
public interface NpcDecisionProvider {
    NpcAction decide(NpcContext context);
}
