package com.emergentvillage.action;

import com.emergentvillage.npc.Npc;
import com.emergentvillage.npc.NpcRepository;
import com.emergentvillage.world.WorldState;
import com.emergentvillage.world.WorldRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Resolves NPC actions into state changes.
 * This is the "Physics Engine" of the social simulation.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ActionExecutor {

    private final NpcRepository npcRepository;
    private final WorldRepository worldRepository;

    @Transactional
    public void execute(Npc npc, NpcAction intent, WorldState world) {
        log.info("NPC {} intent: {} (Reason: {})", npc.getName(), intent.getAction(), intent.getReason());

        // Record history
        npc.setLastAction(intent.getAction().name());
        npc.setLastReason(intent.getReason());

        switch (intent.getAction()) {
            case GATHER:
                executeGather(npc, world);
                break;
            case REST:
                executeRest(npc);
                break;
            case SOCIALIZE:
                executeSocialize(npc);
                break;
            case IDLE:
            default:
                executeIdle(npc);
                break;
        }

        // After any action, time passes...
        npc.setHunger(Math.min(100, npc.getHunger() + 5)); // Base metabolism
        npcRepository.save(npc);
    }

    private void executeGather(Npc npc, WorldState world) {
        if (npc.getEnergy() < 10) {
            log.warn("NPC {} too tired to gather!", npc.getName());
            return;
        }
        int gain = 10;
        npc.setHunger(Math.max(0, npc.getHunger() - gain)); // Eating what found
        npc.setEnergy(Math.max(0, npc.getEnergy() - 15));

        world.setTotalFood(world.getTotalFood() + 2); // Surplus to community
        log.info("NPC {} gathered food.", npc.getName());
    }

    private void executeRest(Npc npc) {
        npc.setEnergy(Math.min(100, npc.getEnergy() + 30));
        npc.setHunger(Math.min(100, npc.getHunger() + 2)); // Resting still uses less energy but time passes
        log.info("NPC {} rested.", npc.getName());
    }

    private void executeSocialize(Npc npc) {
        npc.setEnergy(Math.max(0, npc.getEnergy() - 5));
        // Socialize would update collective memory or NPC-NPC relationships later
        log.info("NPC {} socialized with others.", npc.getName());
    }

    private void executeIdle(Npc npc) {
        log.info("NPC {} is idling.", npc.getName());
    }
}
