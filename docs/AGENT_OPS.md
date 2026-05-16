# docs/AGENT_OPS.md — Raksha-Kavach

## 1. Agent Inventory

| Agent Name | Trigger Type | Function |
|------------|-------------|----------|
| TaskGearMapper | User action | Resolves selected task ID to mandatory gear list |
| RiskMeterEngine | State change | Computes risk level from unchecked gear items |
| IncidentLogAgent | User action | Validates and persists Near Miss entries to Room DB |
| SafetyScoreManager | Scheduled + User action | Increments or resets Safety Score streak |
| NotificationScheduler | Scheduled (daily) | Fires Start-of-Day safety reminder notification |
| DailyQuizAgent | User action | Delivers quiz questions, records responses |
| GenAIAgent | User action / Scheduled | Calls GenAI API at defined integration touchpoint |

---

## 2. Trigger Specifications

| Agent | Trigger |
|-------|---------|
| TaskGearMapper | User selects a task in `TaskSelectorActivity` → task ID emitted |
| RiskMeterEngine | Any gear Check button state changes in `SafetyGearChecklistFragment` |
| IncidentLogAgent | User taps "Submit" on Near Miss entry form in `IncidentLogActivity` |
| SafetyScoreManager | App foreground on new calendar day OR Near Miss successfully written |
| NotificationScheduler | WorkManager periodic task — cron equivalent: daily at configured time |
| DailyQuizAgent | User opens `DailySafetyQuizActivity` |
| GenAIAgent | [ MISSING IN SOURCE — exact trigger point undefined ] |

---

## 3. Input / Output Contracts

### TaskGearMapper
| Field | Type | Required |
|-------|------|----------|
| **Input:** taskId | String | Yes |
| **Output:** gearList | List\<String\> | Yes |
| **Output:** taskDisplayName | String | Yes |

### RiskMeterEngine
| Field | Type | Required |
|-------|------|----------|
| **Input:** checkedGearMap | Map\<String, Boolean\> | Yes |
| **Input:** mandatoryGearList | List\<String\> | Yes |
| **Output:** riskLevel | Enum (LOW / MEDIUM / HIGH / CRITICAL) | Yes |
| **Output:** likelyInjuryDescription | String | Yes |

### IncidentLogAgent
| Field | Type | Required |
|-------|------|----------|
| **Input:** task | String | Yes |
| **Input:** description | String | Yes |
| **Input:** timestamp | Long (auto) | Yes |
| **Output:** insertSuccess | Boolean | Yes |

### SafetyScoreManager
| Field | Type | Required |
|-------|------|----------|
| **Input:** triggerType | Enum (DAY_END / NEAR_MISS_LOGGED) | Yes |
| **Output:** currentStreak | Int | Yes |
| **Output:** streakChanged | Boolean | Yes |

### NotificationScheduler
| Field | Type | Required |
|-------|------|----------|
| **Input:** scheduledTime | String (HH:mm) | Yes |
| **Output:** notificationPayload | title: String, body: String | Yes |

### DailyQuizAgent
| Field | Type | Required |
|-------|------|----------|
| **Input:** quizQuestionSet | List\<Question\> | Yes |
| **Output:** selectedAnswer | String | Yes |
| **Output:** isCorrect | Boolean | Yes |

### GenAIAgent
| Field | Type | Required |
|-------|------|----------|
| **Input:** prompt | String | Yes |
| **Output:** responseText | String | Yes |
| [ All other fields ] | [ MISSING IN SOURCE ] | — |

---

## 4. Tool and Service Access

| Agent | Service | Permission Level | Rate Limits |
|-------|---------|-----------------|-------------|
| IncidentLogAgent | Room DB (NearMiss) | Read / Write | None (local) |
| SafetyScoreManager | SharedPreferences or Room DB | Read / Write | None (local) |
| NotificationScheduler | Android Notification API, WorkManager | Write | System-managed |
| GenAIAgent | GenAI external API | Read (query) | [ MISSING IN SOURCE ] |

---

## 5. Memory and Context Management

- **Session-retained:** Selected task ID, current gear check state, current quiz session state
- **Session-discarded:** Intermediate Risk Meter computations, quiz answer before submission
- **Persisted:** NearMiss records (Room DB), SafetyScore streak (SharedPreferences or Room DB)
- **Token budget:** [ MISSING IN SOURCE — relevant only to GenAI API calls; limit unspecified ]

---

## 6. Error Handling and Retry

| Failure Type | Retries | Backoff | Timeout | Fallback | Escalation |
|-------------|---------|---------|---------|----------|------------|
| Room DB write failure | 1 retry | None | [ MISSING ] | Show error state to user | None |
| Room DB read failure | 1 retry | None | [ MISSING ] | Show empty state + retry button | None |
| GenAI API unavailable | 2 retries | Linear | [ MISSING IN SOURCE ] | Degrade gracefully; hide AI feature | None |
| GenAI malformed response | 0 retries | — | — | Discard; do not render | None |
| Notification permission denied | 0 retries | — | — | In-app prompt to grant permission | None |

---

## 7. Observability

- **Log events:** Task selected, gear checked/unchecked, Near Miss submitted, Safety Score changed, Quiz answered, Notification fired, GenAI call made/failed
- **Metrics:** [ MISSING IN SOURCE — no analytics platform specified ]
- **Alerts:** [ MISSING IN SOURCE ]
- **Distributed tracing:** [ MISSING IN SOURCE — local-only app, no distributed system ]

---

## 8. Deployment and Environment

- **Target environment:** Android device (production = worker/supervisor personal or shared device)
- **Dev/Staging/Prod config:** [ MISSING IN SOURCE — no multi-environment config defined ]
- **Secrets:** GenAI API key — must not be hardcoded; should use `local.properties` or Android Keystore
- **Deployment trigger:** Manual APK install or Play Store distribution — [ MISSING IN SOURCE — exact channel ]

---

## 9. Versioning and Rollback

- **Version scheme:** [ MISSING IN SOURCE — semantic versioning implied but not stated ]
- **Rollback procedure:** [ MISSING IN SOURCE ]
- **Rollback triggers:** [ MISSING IN SOURCE ]
