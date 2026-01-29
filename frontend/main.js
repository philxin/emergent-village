import { gameApi } from './api.js';

const elements = {
    turnNum: document.getElementById('turnNum'),
    totalFood: document.getElementById('totalFood'),
    worldDesc: document.getElementById('worldDesc'),
    npcGrid: document.getElementById('npcGrid'),
    nextTurnBtn: document.getElementById('nextTurnBtn'),
    announceBtn: document.getElementById('announceBtn'),
    announceInput: document.getElementById('announceInput'),
    console: document.getElementById('console')
};

function addLog(msg) {
    const time = new Date().toLocaleTimeString();
    const line = document.createElement('div');
    line.className = 'console-line';
    line.innerHTML = `<span class="console-time">[${time}]</span> ${msg}`;
    elements.console.appendChild(line);
    elements.console.scrollTop = elements.console.scrollHeight;
}

function updateUI(data) {
    const { world, npcs } = data;

    if (world) {
        elements.turnNum.innerText = world.turnNumber;
        elements.totalFood.innerText = world.totalFood;
        elements.worldDesc.innerText = world.description;
    }

    elements.npcGrid.innerHTML = npcs.map(npc => `
        <div class="npc-card">
            <div class="npc-header">
                <div>
                    <div class="npc-name">${npc.name}</div>
                    <div class="npc-role">${npc.currentLocation}</div>
                </div>
                <div class="stat-value" style="font-size: 1rem">$${npc.gold}</div>
            </div>
            
            <div class="npc-stats-bars">
                <div class="stat-row">
                    <div class="stat-row-label">
                        <span>Hunger (High is Bad)</span>
                        <span>${npc.hunger}%</span>
                    </div>
                    <div class="progress-bg">
                        <div class="progress-fill hunger-fill" style="width: ${npc.hunger}%"></div>
                    </div>
                </div>
                <div class="stat-row">
                    <div class="stat-row-label">
                        <span>Energy</span>
                        <span>${npc.energy}%</span>
                    </div>
                    <div class="progress-bg">
                        <div class="progress-fill energy-fill" style="width: ${npc.energy}%"></div>
                    </div>
                </div>
            </div>

            <div class="npc-action-history">
                <div class="history-label">Last Action</div>
                <div class="history-value">${npc.lastAction || 'Wait...'}</div>
                <div class="history-label">Thought</div>
                <div class="history-reason">"${npc.lastReason || 'Waiting for first move...'}"</div>
            </div>

            <div style="font-size: 0.8rem; margin-bottom: 1rem; color: var(--text-secondary); margin-top: 1rem;">
                ${npc.personality}
            </div>

            <div class="npc-memory">
                <strong>Memory:</strong> ${npc.memorySummary}
            </div>
        </div>
    `).join('');
}

async function handleNextTurn() {
    elements.nextTurnBtn.disabled = true;
    addLog("Advancing world state...");
    try {
        const data = await gameApi.nextTurn();
        updateUI(data);
        addLog(`Success. Welcome to Turn ${data.world.turnNumber}.`);
    } catch (err) {
        addLog(`Error: ${err.message}`);
    } finally {
        elements.nextTurnBtn.disabled = false;
    }
}

async function init() {
    addLog("Initializing village connection...");
    try {
        const data = await gameApi.getState();
        updateUI(data);
        addLog("World loaded.");
    } catch (err) {
        addLog("Could not connect to backend server.");
    }
}

async function handleAnnounce() {
    const msg = elements.announceInput.value.trim();
    if (!msg) return;

    elements.announceBtn.disabled = true;
    addLog(`Whispering to the world: "${msg}"`);
    try {
        const data = await gameApi.announce(msg);
        updateUI(data);
        elements.announceInput.value = "";
        addLog("The world has heard your whisper.");
    } catch (err) {
        addLog(`Error: ${err.message}`);
    } finally {
        elements.announceBtn.disabled = false;
    }
}

elements.nextTurnBtn.addEventListener('click', handleNextTurn);
elements.announceBtn.addEventListener('click', handleAnnounce);
init();
