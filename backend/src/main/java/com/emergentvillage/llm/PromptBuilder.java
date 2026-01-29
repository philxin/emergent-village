package com.emergentvillage.llm;

import com.emergentvillage.npc.NpcContext;
import org.springframework.stereotype.Component;

@Component
public class PromptBuilder {

    public String buildNpcPrompt(NpcContext context) {
        return String.format(
                "### IDENTITY\\n" +
                        "You are %s. Your personality: %s.\\n\\n" +
                        "### WORLD CONTEXT\\n" +
                        "Turn: %d. Current Village Food Surplus: %d.\\n" +
                        "WORLD EVENTS: %s\\n\\n" +
                        "### YOUR STATE\\n" +
                        "Hunger: %d/100 (100 is starving), Energy: %d/100 (0 is exhausted), Gold: %d.\\n\\n" +
                        "### RULES\\n" +
                        "1. GATHER: Costs 15 energy, reduces hunger by 10, adds 2 to village food.\\n" +
                        "2. REST: Increases energy by 30, increases hunger by 2.\\n" +
                        "3. SOCIALIZE: Costs 5 energy, improves community memory.\\n" +
                        "4. IDLE: No change, time passes.\\n\\n" +
                        "### MISSION\\n" +
                        "Based on your personality and state, choose your next action. Output ONLY a valid JSON object.\\n"
                        +
                        "{\\n" +
                        "  \"action\": \"GATHER|REST|SOCIALIZE|IDLE\",\\n" +
                        "  \"target\": \"string\",\\n" +
                        "  \"reason\": \"string explanation\"\\n" +
                        "}",
                context.getNpc().getName(), context.getNpc().getPersonality(),
                context.getWorldState().getTurnNumber(), context.getWorldState().getTotalFood(),
                context.getWorldState().getLatestEvent() != null ? context.getWorldState().getLatestEvent() : "None",
                context.getNpc().getHunger(), context.getNpc().getEnergy(), context.getNpc().getGold());
    }
}
