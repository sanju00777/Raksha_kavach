# docs/ARCHITECTURE.md — Raksha-Kavach

## 1. System Overview

- **Purpose:** Android application that audits worker PPE compliance by mapping tasks to mandatory safety gear, visualizing risk, logging Near Miss incidents, and building safety culture via quiz and score streak.
- **Deployment target:** Android device (single-device, local-first)
- **Scale target:** Single worker or site supervisor per device; no multi-tenant or server-side scale requirement stated in source

---

## 2. Component Inventory

| Component | Type | Function |
|-----------|------|----------|
| TaskSelectorActivity | Android Activity | Entry screen; worker selects job for the day |
| SafetyGearChecklistFragment | Android Fragment | Renders task-specific gear list with Check buttons |
| RiskMeterView | UI Component | Visualizes "Likely Injury" level based on unchecked gear |
| IncidentLogActivity | Android Activity | Near Miss entry form and history list |
| AvatarFragment | Android Fragment | Simulated 3D Avatar showing mandatory gear per task |
| DailySafetyQuizActivity | Android Activity | Presents daily safety questions, records responses |
| SafetyScoreManager | Logic Component | Tracks consecutive accident-free day streak |
| NearMiss (Room Entity) | Data Layer | Persists Near Miss incident records |
| NearMissDao | Data Layer | Room DAO: insert and queryAll for NearMiss |
| AppDatabase | Data Layer | Room database singleton |
| NotificationScheduler | System Component | Schedules and fires Start-of-Day safety reminder |
| GenAI Integration | External Service | GenAI model/API — exact touchpoint unspecified in source |

---

## 3. System Architecture (Textual)

**Pattern:** Single-module Android application, MVVM implied by Room + Fragment usage; local-first with no backend specified.

```
UI Layer
├── TaskSelectorActivity
├── SafetyGearChecklistFragment   ← driven by selected Task
├── RiskMeterView                 ← driven by Checklist state
├── AvatarFragment                ← driven by selected Task
├── IncidentLogActivity
├── DailySafetyQuizActivity
└── [Safety Score display]

Logic Layer
├── SafetyScoreManager            ← streak logic, SharedPreferences or Room
├── TaskGearMapper                ← maps Task → mandatory gear list
└── GenAI Integration             ← [touchpoint unspecified]

Data Layer (Room DB)
├── AppDatabase
├── NearMiss entity
└── NearMissDao

System Layer
└── NotificationScheduler         ← WorkManager or AlarmManager, daily trigger
```

---

## 4. Data Flow

### Task Selection → Checklist → Risk Meter
1. Worker opens app → `TaskSelectorActivity` presents task list
2. Worker selects task (e.g., "Welding") → task ID passed to `SafetyGearChecklistFragment`
3. `TaskGearMapper` resolves task → gear list (Helmet, Gloves, Boots, Goggles, etc.)
4. Checklist renders with Check buttons; worker checks items
5. Unchecked items feed `RiskMeterView` → risk level visualized

### Task Selection → Avatar
1. Selected task ID passed to `AvatarFragment`
2. `TaskGearMapper` resolves mandatory gear set
3. Avatar renders worker figure with mandatory gear overlaid

### Near Miss Logging
1. Worker opens `IncidentLogActivity` → fills task, description fields
2. On submit → `NearMissDao.insert()` writes to Room DB with auto-timestamp
3. History view → `NearMissDao.queryAll()` returns all records

### Safety Score
1. `SafetyScoreManager` reads current streak on app open
2. If no Near Miss logged for today → streak increments at end of day
3. Near Miss or accident logged → streak resets (exact reset rule unspecified in source)

### Start-of-Day Notification
1. `NotificationScheduler` registered at app install / first launch
2. Daily trigger fires → pushes "Start-of-Day" safety reminder notification to device

---

## 5. Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Kotlin |
| Platform | Android |
| UI Animations | Lottie Animations |
| UI Icons | High-quality icon assets |
| Local Database | Room DB (androidx.room) |
| Notification Scheduling | WorkManager or AlarmManager |
| GenAI | [ MISSING IN SOURCE — specific model/API ] |
| Build | Gradle |
| Versions | [ MISSING IN SOURCE — specific SDK/library versions ] |

---

## 6. Integration Specifications

| Integration | Type | Auth | Data Exchanged | Direction |
|-------------|------|------|----------------|-----------|
| Room DB | Local library | None | NearMiss records (id, task, description, timestamp) | Read/Write |
| Lottie | Local library | None | Animation JSON assets | Read |
| WorkManager / AlarmManager | Android system API | None | Notification trigger schedule | Write |
| GenAI API | External HTTP API | [ MISSING IN SOURCE ] | [ MISSING IN SOURCE — prompt/response ] | [ MISSING IN SOURCE ] |

---

## 7. Data Models

### NearMiss
| Field | Type | Required | Notes |
|-------|------|----------|-------|
| id | Int (PrimaryKey, autoGenerate) | Yes | Room auto-increment |
| task | String | Yes | Task name at time of incident |
| description | String | Yes | Worker's description of near miss |
| timestamp | Long | Yes | Unix timestamp, auto-filled on insert |

### SafetyScore (implied)
| Field | Type | Required | Notes |
|-------|------|----------|-------|
| currentStreak | Int | Yes | Consecutive accident-free days |
| lastUpdatedDate | String | Yes | Date of last streak increment |

### TaskGearMapping (implied)
| Field | Type | Required | Notes |
|-------|------|----------|-------|
| taskId | String | Yes | Unique task identifier |
| taskName | String | Yes | Display name (e.g., "Welding") |
| requiredGear | List\<String\> | Yes | e.g., ["Helmet", "Gloves", "Goggles"] |

---

## 8. Security Architecture

[ MISSING IN SOURCE — auth, authorization, encryption, network security, secrets ]

---

## 9. Infrastructure and Scaling

- **Hosting:** On-device only; no server infrastructure stated
- **Scaling strategy:** Single-user per device; no multi-user or cloud sync stated
- **Backup/DR:** [ MISSING IN SOURCE ]

---

## 10. Known Constraints and Technical Debt

- GenAI integration point is unnamed — feature coupling is undefined until resolved
- "3D Avatar (simulated)" scope is ambiguous — real 3D engine vs. animated 2D asset not decided
- Full task list and task-to-gear mapping not provided in source — must be hardcoded or seeded
- Daily Safety Quiz question bank absent from source — content must be authored separately
- No backend specified — Incident Log is local-only; no sync, analytics, or supervisor dashboard possible without architectural addition
- Safety Score reset trigger partially defined ("Near Miss" resets implied but exact rule not stated)
