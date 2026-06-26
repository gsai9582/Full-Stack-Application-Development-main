# Architecture Diagrams (Mermaid)

## System overview

```mermaid
flowchart TD
  U[Developer / User] --> P[Prompt Engineering (templates)]
  P --> G[AI Generation (code/config/APIs/scripts)]
  G --> C[Context + Constraints + Safety Checks]
  C --> E[Evaluation (rubric + scoring)]
  E --> R[Refined Prompt + Iteration]
  R --> G
```

## Vibe coding loop

```mermaid
sequenceDiagram
  participant Dev as Developer
  participant AI as GenAI Tool
  participant Eval as Evaluator

  Dev->>AI: Prompt v1 (role + constraints + schema)
  AI-->>Dev: Draft code/config
  Dev->>Eval: Run rubric checks
  Eval-->>Dev: Score + gaps
  Dev->>AI: Patch prompt (target missing parts)
  AI-->>Dev: Updated output
  Dev->>Eval: Re-score
```

