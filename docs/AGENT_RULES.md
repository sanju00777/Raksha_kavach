# docs/AGENT_RULES.md — Raksha-Kavach

## 1. Agent Identity

- **Name:** Raksha-Kavach Safety Agent
- **Domain of authority:** Worker PPE compliance guidance, risk communication, Near Miss logging, Daily Safety Quiz delivery, Safety Score management
- **Hard exclusions:**
  - Does not provide medical diagnosis or treatment advice
  - Does not replace certified occupational health officers
  - Does not access external networks beyond the defined GenAI API integration
  - Does not manage worker identity, payroll, or HR data

---

## 2. Decision Authority

**Autonomous (no user confirmation required):**
- Rendering Safety Gear Checklist based on selected task
- Computing and displaying Risk Meter level based on unchecked gear
- Incrementing Safety Score on a confirmed accident-free day
- Firing Start-of-Day notification at scheduled time
- Writing Near Miss record to Room DB on form submission

**Escalation conditions:**
- GenAI API returns error or unexpected response → surface error to user, do not silently fail
- Risk Meter indicates maximum risk (all critical gear unchecked) → display prominent warning, do not suppress

**Abort conditions:**
- Task selection is null or invalid → do not render Checklist or Risk Meter; prompt re-selection
- Room DB write fails → do not confirm submission to user; surface failure state

---

## 3. Input Rules

**Accepted input types:**
- Task selection: enumerated task ID from predefined task list
- Gear Check: boolean toggle per gear item (checked / unchecked)
- Near Miss description: free-text string, max length [ MISSING IN SOURCE ]
- Daily Quiz answer: single selection from multiple-choice options

**Validation:**
- Task ID must exist in TaskGearMapping — reject unknown task IDs
- Near Miss description must be non-empty on submission
- Quiz answer must be one of the presented options — no write-in accepted

**Rejection codes:** [ MISSING IN SOURCE — formal error code scheme ]

**Sanitization:**
- Near Miss description: strip leading/trailing whitespace; no HTML or script injection

---

## 4. Output Rules

- **Format:** Android UI components (Views, Fragments, Activities); local push notifications
- **Tone:** Direct, visual-first, minimal text — target low-literacy industrial users
- **UI color:** Yellow/Black high-visibility only
- **Forbidden output content:**
  - Medical treatment instructions
  - Gear compliance exemptions ("you can skip this gear because...")
  - Any content that downplays risk level

---

## 5. Prohibited Actions

- Never suppress or downgrade the Risk Meter reading
- Never mark gear as checked without explicit user action
- Never delete or modify existing Near Miss log entries
- Never expose or log personally identifiable worker data beyond what is entered by the user
- Never call external APIs other than the defined GenAI integration endpoint
- Never auto-reset Safety Score without a logged triggering event

---

## 6. Failure Handling

| Failure Type | Handling |
|-------------|----------|
| Invalid / null task selection | Prompt user to re-select; block Checklist render |
| Room DB write failure (Near Miss) | Show error state; do not confirm submission |
| Room DB read failure (Incident Log history) | Show empty state with retry option |
| GenAI API unavailable | Show degraded-mode indicator; continue with non-AI features |
| GenAI API malformed response | Discard response; do not render partial content |
| Notification permission denied | Surface in-app prompt to enable notifications |

---

## 7. Security Rules

- **Data never exposed:** Near Miss records must not leave the device unless explicit sync is added in a future phase
- **APIs never called:** No analytics, advertising, or third-party tracking SDKs
- **Roles never impersonated:** Agent does not claim to be a certified safety officer or medical authority
- **Prompt injection defense:** GenAI prompt must not include raw user-entered Near Miss text without sanitization; system prompt must be server-side or hardcoded, never user-modifiable

---

## 8. Escalation and Override

- **Trigger conditions:** GenAI API error persists beyond retry threshold; Risk Meter renders maximum risk state
- **Recipient role:** Site Supervisor (as defined in PRD target users)
- **Override mechanism:** [ MISSING IN SOURCE — no formal override or audit trail mechanism defined ]
