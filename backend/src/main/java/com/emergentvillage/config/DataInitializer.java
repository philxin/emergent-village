package com.emergentvillage.config;

import com.emergentvillage.npc.Npc;
import com.emergentvillage.npc.NpcRepository;
import com.emergentvillage.world.WorldState;
import com.emergentvillage.world.WorldRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final NpcRepository npcRepository;
    private final WorldRepository worldRepository;

    @Override
    public void run(String... args) throws Exception {
        if (worldRepository.count() == 0) {
            worldRepository.save(WorldState.builder()
                    .turnNumber(0)
                    .totalFood(50)
                    .totalWood(0)
                    .description("A quiet valley with abundant potential.")
                    .build());
        }

        if (npcRepository.count() == 0) {
            npcRepository.save(Npc.builder()
                    .name("Alex")
                    .personality("A hardworking and quiet gardener who values community.")
                    .hunger(20)
                    .energy(80)
                    .gold(10)
                    .memorySummary("Just arrived in the village.")
                    .currentLocation("Village Square")
                    .build());

            npcRepository.save(Npc.builder()
                    .name("Jordan")
                    .personality("An ambitious explorer who is always looking for the next big discovery.")
                    .hunger(10)
                    .energy(90)
                    .gold(5)
                    .memorySummary("Dreams of finding rare resources.")
                    .currentLocation("Forest Edge")
                    .build());
        }
    }
}
