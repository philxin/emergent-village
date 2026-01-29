package com.emergentvillage.llm;

import com.emergentvillage.action.ActionType;
import com.emergentvillage.action.NpcAction;
import com.emergentvillage.npc.Npc;
import com.emergentvillage.npc.NpcContext;
import org.springframework.stereotype.Service;

import java.util.Random;

/**
 * A mock provider for testing.
 * Real implementation will call LLM API.
 */
@Service
public class MockDecisionProvider implements NpcDecisionProvider {

    private final Random random = new Random();

    @Override
    public NpcAction decide(NpcContext context) {
        Npc npc = context.getNpc();

        NpcAction.NpcActionBuilder builder = NpcAction.builder();

        if (npc.getHunger() > 50) {
            builder.action(ActionType.GATHER).reason("I am getting hungry.");
        } else if (npc.getEnergy() < 30) {
            builder.action(ActionType.REST).reason("I need some sleep.");
        } else {
            // Random choice
            ActionType[] types = { ActionType.SOCIALIZE, ActionType.GATHER, ActionType.IDLE };
            builder.action(types[random.nextInt(types.length)]).reason("Just feel like it.");
        }

        return builder.build();
    }
}
