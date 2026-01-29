const API_BASE = "http://localhost:8080/api/game";

export const gameApi = {
    async getState() {
        const response = await fetch(`${API_BASE}/state`);
        if (!response.ok) throw new Error("Failed to fetch state");
        return await response.json();
    },

    async nextTurn() {
        const response = await fetch(`${API_BASE}/next-turn`, { method: 'POST' });
        if (!response.ok) throw new Error("Failed to process turn");
        return await response.json();
    },

    async announce(message) {
        const response = await fetch(`${API_BASE}/announce`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ message })
        });
        if (!response.ok) throw new Error("Failed to send announcement");
        return await response.json();
    }
};
