# docs/PRD.md — Raksha-Kavach

## 1. Product Identity

- **Product name:** Raksha-Kavach
- **Tagline:** Worker Safety Auditor
- **Problem statement:** Construction and factory workers in small towns neglect PPE (Safety Gear) because they find it cumbersome or believe they are "Safe enough." No visual mechanism exists to communicate the Risk Level of a specific task to the worker before they begin.

---

## 2. Target Users

- **Primary segments:**
  - Construction workers in small towns (unorganized sector)
  - Factory workers in India's growing industrial facilities
- **Roles:**
  - Worker — selects task, checks gear, logs near misses, takes daily quiz
  - Site Supervisor — uses app as a visual audit tool for worker compliance
- **Pain points:**
  - No visual way to see risk level tied to a specific task
  - PPE perceived as cumbersome, compliance culture absent
  - No structured mechanism to report or learn from Near Misses

---

## 3. Goals and Success Metrics

- **Business / Impact goals:**
  - Reduce workplace fatalities in the unorganized sector (Occupational Health)
  - Prioritize safety of the labor force (Worker Dignity)
  - Build a "Safety-First" mindset in India's growing factories (Industrial Safety)
- **Success criteria (explicit in source):**
  - Safety Checklist must be specific to the task selected
  - App must send a "Start-of-Day" safety reminder notification
  - UI must be high-visibility (Yellow/Black) for industrial use
- **KPIs / OKRs:** [ MISSING IN SOURCE ]

---

## 4. Feature Scope

### v1 / MVP In-Scope
- **Task Selector** — Worker chooses the job for the day (e.g., "Welding", "Height Work", "Digging Trench")
- **Safety Gear Checklist** — Task-specific list: Helmet, Gloves, Boots, Goggles with Check buttons
- **Risk Meter** — Visual display of "Likely Injury" if gear is ignored
- **Incident Log** — Report "Near Misses" to prevent future accidents
- **3D Avatar (simulated)** — Visual showing mandatory gear worn for the selected task
- **Daily Safety Quiz** — Culture-building feature to reinforce caution
- **Safety Score** — Increases as worker completes consecutive days without accidents
- **Start-of-Day notification** — Reminder pushed to the worker at day start

### Out of Scope
[ MISSING IN SOURCE ]

### Future / Backlog
[ MISSING IN SOURCE ]

---

## 5. Non-Functional Requirements

- **UI:** High-visibility Yellow/Black color scheme for industrial outdoor use
- **UI library:** Lottie Animations or high-quality icons for safety gear representation
- **Platform:** Android
- **Performance:** [ MISSING IN SOURCE ]
- **Accessibility:** Visual-first design for low-literacy users (implied by icon/animation usage)
- **Localization:** [ MISSING IN SOURCE ]
- **Security:** [ MISSING IN SOURCE ]

---

## 6. Constraints and Dependencies

- **Database:** Room DB for Near Miss logs
- **Logic engine:** Safety Score streak computation (consecutive accident-free days)
- **GenAI integration:** Implied by program title "Android App Development using GenAI" — exact integration point not specified in source
- **Platform constraint:** Android only

---

## 7. Assumptions

- Workers have access to individual Android devices or share a site device
- Task list (Welding, Height Work, Digging Trench, etc.) is finite and predefined
- Gear mapping per task is deterministic and maintainable in local config or DB
- "3D Avatar (simulated)" does not require a real-time 3D engine — a static or animated 2D representation qualifies
- "Start-of-Day" notification is a local push notification, not server-driven

---

## 8. Open Questions

- Which GenAI model or API backs the app, and at which feature (Risk Meter? Quiz generation? Avatar?)
- Full enumeration of tasks beyond Welding, Height Work, Digging Trench
- Exact gear list per task (source only lists Helmet, Gloves, Boots, Goggles as examples)
- Whether Incident Log is local-only (Room DB) or synced to a backend
- Multi-user / supervisor dashboard requirement
- Target Android API level / minimum SDK
- Whether Safety Score resets on a reported Near Miss or only on a logged accident
