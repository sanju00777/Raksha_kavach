# docs/PLAN.md — Raksha-Kavach

## 1. Project Overview

Raksha-Kavach is an Android application developed under the MindMatrix VTU Internship Program (Project Title: 42) that functions as a Worker Safety Auditor. It targets construction and factory workers in small towns who routinely neglect PPE. The app allows a worker or site supervisor to select a task, view mandatory safety gear on a simulated 3D avatar, check off gear compliance, assess risk via a Risk Meter, log Near Miss incidents, and build a safety culture through a Daily Safety Quiz and a Safety Score streak system.

---

## 2. Phase Index

| Phase | Name | Goal | Status |
|-------|------|------|--------|
| 1 | Foundation & Core UI | Project scaffold, Task Selector, Safety Gear Checklist, Room DB | Done |
| 2 | Feature Implementation | Risk Meter, Incident Log, 3D Avatar, Daily Safety Quiz, Safety Score | Done |
| 3 | Polish & Delivery | Start-of-Day notification, UI hardening (Yellow/Black), GenAI integration, testing | Done |

---

## 3. Phase Details

### Phase 1 — Foundation & Core UI

**1. Phase goal**
Establish the Android project base, implement the Task Selector and Safety Gear Checklist screens, and wire up the Room DB schema for Near Miss logs.

**2. Entry criteria**
- Android project initialized with Yellow/Black UI theme
- Development environment configured for Lottie / high-quality icon assets

**3. Exit criteria**
- Task Selector functional: worker can choose a job (Welding, Height Work, Digging Trench)
- Safety Gear Checklist rendered per selected task with Check buttons (Helmet, Gloves, Boots, Goggles)
- Room DB instantiated with NearMiss entity and DAO

**4. Milestones**
- **Project Scaffold & Theme** — Android project, Yellow/Black theme, launcher icon
- **Task Selector Screen** — Task list UI, in-session task selection state
- **Safety Gear Checklist Screen** — Task-specific checklist with Check buttons, Lottie/icon assets
- **Room DB — Near Miss Schema** — `NearMiss` entity, DAO, AppDatabase

**5. Task breakdown**
1. Initialize Android project (Kotlin)
2. Define Yellow/Black global theme and typography
3. Build `TaskSelectorActivity` with task list
4. Build `SafetyGearChecklistFragment` driven by selected task
5. Implement Check button checked/unchecked state per gear item
6. Integrate Lottie or icon assets per gear type
7. Define `NearMiss` Room entity: id, task, description, timestamp
8. Write `NearMissDao`: insert, queryAll
9. Instantiate `AppDatabase` singleton

**6. Dependencies**
- Intra-phase: Task Selector must complete before Checklist can be task-driven
- External: `lottie-android` and `room-runtime` in `build.gradle`

**7. Effort and priority signals**
[ MISSING IN SOURCE ]

**8. Risks**
- Full task-to-gear mapping not enumerated in source — [ NO MITIGATION STATED ]
- Low-end device compatibility range not specified — [ NO MITIGATION STATED ]

---

### Phase 2 — Feature Implementation

**1. Phase goal**
Implement Risk Meter, Incident Log UI, simulated 3D Avatar, Daily Safety Quiz, and Safety Score logic.

**2. Entry criteria**
- Phase 1 complete and validated
- Task Selector and Checklist screens functional
- Room DB operational

**3. Exit criteria**
- Risk Meter displays "Likely Injury" visual per task/gear state
- Incident Log allows Near Miss entry and persists to Room DB
- 3D Avatar (simulated) renders mandatory gear for selected task
- Daily Safety Quiz presents questions and records responses
- Safety Score increments on consecutive accident-free days

**4. Milestones**
- **Risk Meter** — Visual risk indicator tied to unchecked gear items
- **Incident Log Screen** — Near Miss entry form + Room DB write + history view
- **3D Avatar (simulated)** — Task-driven avatar showing mandatory PPE
- **Daily Safety Quiz** — Question set, answer flow, result feedback
- **Safety Score Logic** — Streak counter, increment/reset rules

**5. Task breakdown**
1. Design Risk Meter UI component (visual scale showing Likely Injury level)
2. Wire Risk Meter to unchecked gear items from Checklist
3. Build Incident Log entry screen (task, description, timestamp auto-fill)
4. Implement Room DB insert via NearMissDao on submission
5. Build Incident Log history list from Room DB queryAll
6. Build simulated Avatar screen — static/animated 2D representation of worker + gear per task
7. Map each task to mandatory gear set for avatar rendering
8. Build Daily Safety Quiz screen — question, options, submit, feedback
9. Implement Safety Score: local SharedPreferences or Room entity for streak
10. Define reset trigger for Safety Score (Near Miss logged or accident recorded)

**6. Dependencies**
- Intra-phase: Incident Log UI depends on Room DB (Phase 1); Risk Meter depends on Checklist state (Phase 1)
- External: Quiz question content (not provided in source) must be authored

**7. Effort and priority signals**
[ MISSING IN SOURCE ]

**8. Risks**
- "3D Avatar (simulated)" scope ambiguity — source says "simulated," but asset creation effort undefined — [ NO MITIGATION STATED ]
- Daily Safety Quiz question bank not provided in source — [ NO MITIGATION STATED ]
- GenAI integration point not specified — may affect Risk Meter or Quiz — [ NO MITIGATION STATED ]

---

### Phase 3 — Polish & Delivery

**1. Phase goal**
Deliver Start-of-Day notification, finalize Yellow/Black UI compliance across all screens, integrate GenAI component, and complete testing.

**2. Entry criteria**
- Phase 2 complete and validated
- All core features functional end-to-end

**3. Exit criteria**
- Start-of-Day safety reminder notification fires daily
- All screens pass Yellow/Black high-visibility UI review
- GenAI integration operational (exact feature TBD per open question)
- App passes functional testing against all 3 success criteria from source

**4. Milestones**
- **Start-of-Day Notification** — Local push notification scheduler
- **UI Hardening** — Yellow/Black audit across all screens, icon/animation quality pass
- **GenAI Integration** — Identified feature integrated with GenAI model/API
- **Testing & Submission** — Functional test against success criteria, build artifact

**5. Task breakdown**
1. Implement `WorkManager` or `AlarmManager` for daily Start-of-Day notification
2. Author notification content (safety reminder copy)
3. Audit all screens for Yellow/Black compliance
4. Replace any placeholder icons with final Lottie/high-quality assets
5. Integrate GenAI API at identified touchpoint
6. Test: Safety Checklist specificity per task
7. Test: Start-of-Day notification fires correctly
8. Test: UI legibility under industrial (outdoor, bright light) conditions
9. Produce release build APK

**6. Dependencies**
- Intra-phase: UI hardening depends on all screens from Phase 2 being complete
- External: GenAI API credentials / model access

**7. Effort and priority signals**
[ MISSING IN SOURCE ]

**8. Risks**
- GenAI integration scope undefined — could expand Phase 3 significantly — [ NO MITIGATION STATED ]
- Outdoor UI legibility cannot be verified without physical device testing — [ NO MITIGATION STATED ]

---

## 4. Timeline

[ MISSING IN SOURCE — Timeline ]

---

## 5. Full Risk Register

| Risk | Phase | Mitigation |
|------|-------|------------|
| Full task-to-gear mapping not enumerated in source | 1 | [ NO MITIGATION STATED ] |
| Low-end Android device compatibility range not specified | 1 | [ NO MITIGATION STATED ] |
| "3D Avatar (simulated)" asset creation effort undefined | 2 | [ NO MITIGATION STATED ] |
| Daily Safety Quiz question bank absent from source | 2 | [ NO MITIGATION STATED ] |
| GenAI integration point and scope not specified | 2, 3 | [ NO MITIGATION STATED ] |
| Outdoor/industrial UI legibility unverifiable without physical device | 3 | [ NO MITIGATION STATED ] |

---

## 6. Dependency Map

| Dependency | From | To | Type |
|------------|------|----|------|
| Task selection state | Task Selector (Phase 1) | Safety Gear Checklist (Phase 1) | Intra-phase |
| Task selection state | Task Selector (Phase 1) | Risk Meter (Phase 2) | Cross-phase |
| Task selection state | Task Selector (Phase 1) | 3D Avatar (Phase 2) | Cross-phase |
| Room DB NearMiss schema | Phase 1 | Incident Log UI (Phase 2) | Cross-phase |
| All screens complete | Phase 2 | UI Hardening (Phase 3) | Cross-phase |
| Lottie library | External | Phase 1 | External |
| Room library | External | Phase 1 | External |
| GenAI API credentials | External | Phase 3 | External |
| WorkManager / AlarmManager | External | Phase 3 | External |
