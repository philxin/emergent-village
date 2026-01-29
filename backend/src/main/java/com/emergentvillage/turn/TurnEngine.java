package com.emergentvillage.turn;

import com.emergentvillage.action.ActionExecutor;
import com.emergentvillage.action.NpcAction;
import com.emergentvillage.llm.NpcDecisionProvider;
import com.emergentvillage.npc.Npc;
import com.emergentvillage.npc.NpcContext;
import com.emergentvillage.npc.NpcRepository;
import com.emergentvillage.world.WorldState;
import com.emergentvillage.world.WorldRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * Orchestrates the progression of time and NPC actions.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class TurnEngine {

    private final NpcRepository npcRepository;
    private final WorldRepository worldRepository;
    private final NpcDecisionProvider decisionProvider;
    private final ActionExecutor actionExecutor;

    @Transactional
    public void processNextTurn() {
        WorldState currentWorld = worldRepository.findFirstByOrderByTurnNumberDesc()
                .orElseGet(() -> createInitialWorld());

        log.info("--- Starting Turn {} ---", currentWorld.getTurnNumber() + 1);

        List<Npc> npcs = npcRepository.findAll();

        // 1. Collect Intentions
        for (Npc npc : npcs) {
            NpcContext context = NpcContext.builder()
                    .npc(npc)
                    .worldState(currentWorld)
                    .build();

            try {
                NpcAction action = decisionProvider.decide(context);
                // 2. Resolve Actions (Execution Layer)
                actionExecutor.execute(npc, action, currentWorld);
            } catch (Exception e) {
                log.error("Failed to get decision for NPC {}: {}", npc.getName(), e.getMessage());
            }
        }

        // 3. Update World Progress
        currentWorld.setTurnNumber(currentWorld.getTurnNumber() + 1);
        worldRepository.save(currentWorld);

        log.info("--- End of Turn {} ---", currentWorld.getTurnNumber());
    }

    private WorldState createInitialWorld() {
        WorldState initial = WorldState.builder()
                .turnNumber(0)
                .totalFood(100)
                .totalWood(0)
                .description("A new village is born.")
                .build();
        return worldRepository.save(initial);
    }
}
