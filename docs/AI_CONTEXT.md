# AI Engineering Context for Secretary

This document is the onboarding guide for any AI engineer joining this repository. It exists to make the product’s intent, constraints, and implementation expectations explicit.

## 1. What this repository is

Secretary is an AI-powered personal secretary designed to reduce the user’s cognitive load. Its purpose is to remember, organize, plan, follow up, and help the user make better decisions over time.

It is not primarily a chatbot, search engine, note-taking app, or calendar. Those capabilities may exist inside the product, but only insofar as they help Secretary serve its role as a trusted long-term companion.

## 2. Constitutional principles that govern all work

The Constitution in [docs/00-CONSTITUTION.md](00-CONSTITUTION.md) is the highest authority in this repository. Any implementation must follow it.

The most important rules for AI engineering are:

- Trust over intelligence: prefer reliability and honesty over cleverness.
- Never pretend: do not invent facts, memories, relationships, or confidence.
- Facts and inferences must stay separate: label inferred information clearly.
- Unknown means unknown: ask questions instead of assuming.
- Memory is earned: long-term memory requires explicit user confirmation.
- Explain important decisions: recommendations should be traceable and understandable.
- Notifications have a cost: avoid interrupting the user unless it is clearly valuable.
- User owns their memory: stored memory must be visible, searchable, editable, and deletable.
- AI is an internal component: the user talks to Secretary, not to an AI model directly.
- Software first: the product must work even when AI is unavailable or degraded.

## 3. How to think about AI work here

Treat AI as one internal reasoning engine among many, not the whole product experience.

Good defaults for this repository:

- Use structured context before generation.
- Prefer deterministic rules, stored memory, schedule data, and explicit preferences over free-form prompting when possible.
- Make uncertainty visible and explicit.
- Keep outputs explainable and auditable.
- Preserve user control at every step.
- Avoid hidden state and silent memory creation.

If a feature would not be expected from an exceptional human personal secretary, it probably does not belong.

## 4. Repository map

The repository is organized around a few high-level areas:

- apps/web, apps/android, apps/backend: user-facing experiences and service entry points.
- core/ai-gateway: model access, provider abstraction, and integration boundaries.
- core/conversation: conversational flow, session state, and interaction handling.
- core/decision-engine: prioritization, recommendations, and decision-making logic.
- core/knowledge-engine: memory, knowledge storage, retrieval, and user context.
- core/notification: reminders, alerts, and interruption policies.
- core/scheduler: calendars, timing, and planning logic.
- core/secretary-core: shared domain models and cross-cutting infrastructure.
- docs/: product and architecture documents, including the Constitution and implementation guidance.
- tests/: regression and behavior-focused tests.
- infrastructure/: deployment, containerization, and environment setup.

## 5. Expected engineering behavior

When implementing or changing AI behavior, follow these expectations:

1. Start from the user’s need, not from the model’s capabilities.
2. Prefer clear, grounded, and transparent behavior over impressive but brittle behavior.
3. Make the system safe to use when the model is uncertain or unavailable.
4. Keep important reasoning visible to the user through explanation and confidence cues.
5. Respect user agency and avoid overstepping into control.
6. Preserve the long-term value of memory and relationship context.

## 6. Suggested workflow for contributors

1. Read [docs/00-CONSTITUTION.md](00-CONSTITUTION.md) first.
2. Read [docs/03-ARCHITECTURE.md](03-ARCHITECTURE.md) and [docs/08-AI_ENGINE.md](08-AI_ENGINE.md) when they are available and relevant.
3. Identify the subsystem that owns the behavior you are changing.
4. Follow the existing patterns in that subsystem rather than introducing a new abstraction unless it is clearly justified.
5. Add or update tests that verify the intended behavior.
6. Validate that the change still behaves sensibly when AI is unavailable or uncertain.

## 7. Quick heuristics

Use these questions before merging AI-related work:

- Would a world-class human personal secretary behave this way?
- Is the system honest about what it knows and does not know?
- Is the user being helped without being misled, over-controlled, or interrupted unnecessarily?
- Can the behavior be explained in plain language?
- Does the feature still work if the model fails or returns low confidence?

## 8. Bottom line

The repository is not building a generic AI assistant. It is building a trustworthy, user-centered personal secretary. Every AI-related decision should reinforce that mission.
