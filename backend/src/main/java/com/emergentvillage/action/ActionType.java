package com.emergentvillage.action;

/**
 * Defines the types of actions an NPC can take.
 */
public enum ActionType {
    GATHER, // Collect resources (food)
    REST, // Restore energy
    SOCIALIZE, // Interact with other NPCs
    EXPLORE, // Discover new things or areas (for later)
    IDLE // Do nothing
}
