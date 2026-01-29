emergent-village/
├── README.md                     # 项目总纲（系统宪法）
├── frontend/                     # 前端（观察窗口）
│   ├── README.md                 # 前端技术栈与边界说明
│   ├── index.html
│   ├── main.js
│   ├── api.js
│   └── style.css
│
├── backend/                      # 后端（世界本身）
│   ├── README.md                 # 后端架构说明
│   ├── pom.xml
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/
│           │       └── emergentvillage/
│           │           ├── Application.java
│           │           │
│           │           ├── world/            # 世界事实
│           │           │   ├── WorldState.java
│           │           │   ├── WorldService.java
│           │           │   └── WorldRepository.java
│           │           │
│           │           ├── turn/             # 回合引擎
│           │           │   ├── TurnEngine.java
│           │           │   └── TurnService.java
│           │           │
│           │           ├── npc/              # NPC 系统
│           │           │   ├── Npc.java
│           │           │   ├── NpcContext.java
│           │           │   ├── NpcService.java
│           │           │   └── NpcRepository.java
│           │           │
│           │           ├── action/           # 行为与执行
│           │           │   ├── NpcAction.java
│           │           │   ├── ActionType.java
│           │           │   └── ActionExecutor.java
│           │           │
│           │           ├── llm/              # LLM 决策层
│           │           │   ├── NpcDecisionProvider.java
│           │           │   ├── PromptBuilder.java
│           │           │   └── OpenAiDecisionProvider.java
│           │           │
│           │           ├── controller/       # API 层
│           │           │   ├── GameController.java
│           │           │   └── AdminController.java
│           │           │
│           │           └── config/            # 配置
│           │               ├── LlmConfig.java
│           │               └── AppConfig.java
│           │
│           └── resources/
│               ├── application.yml
│               └── prompts/                  # Prompt 模板
│                   └── npc-decision-v1.txt
│
└── docker/                       # 部署相关
    ├── docker-compose.yml
    ├── backend.Dockerfile
    └── frontend.Dockerfile
