package com.emergentvillage.controller;

import com.emergentvillage.npc.Npc;
import com.emergentvillage.npc.NpcRepository;
import com.emergentvillage.turn.TurnEngine;
import com.emergentvillage.world.WorldState;
import com.emergentvillage.world.WorldRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/game")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class GameController {

    private final TurnEngine turnEngine;
    private final WorldRepository worldRepository;
    private final NpcRepository npcRepository;

    @GetMapping("/state")
    public Map<String, Object> getState() {
        Map<String, Object> state = new HashMap<>();
        state.put("world", worldRepository.findFirstByOrderByTurnNumberDesc().orElse(null));
        state.put("npcs", npcRepository.findAll());
        return state;
    }

    @PostMapping("/next-turn")
    public Map<String, Object> nextTurn() {
        turnEngine.processNextTurn();
        return getState();
    }

    @PostMapping("/announce")
    public Map<String, Object> announce(@RequestBody Map<String, String> payload) {
        String message = payload.get("message");
        WorldState current = worldRepository.findFirstByOrderByTurnNumberDesc()
                .orElseThrow(() -> new RuntimeException("No world state found"));
        current.setLatestEvent(message);
        worldRepository.save(current);
        return getState();
    }
}
