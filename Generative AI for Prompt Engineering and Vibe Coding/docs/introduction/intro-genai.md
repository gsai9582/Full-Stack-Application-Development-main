# Introduction to Generative AI (for Software Dev)

## What is Generative AI?
Generative AI is a class of models that can generate new content (text, code, configuration, diagrams) based on patterns learned from data.

In software engineering, it can:
- draft code and templates
- explain concepts
- propose fixes and improvements
- generate tests and documentation
- output infrastructure-as-code (IaC)

## AI-assisted software development
Typical AI-assisted software development loop:
1. Developer describes an intent (feature/story/bug)
2. AI generates code and/or plans
3. Developer reviews
4. Tests/linters run
5. AI iterates based on feedback

## Role of Prompt Engineering
Prompt engineering is the practice of designing instructions so the model:
- understands task boundaries and constraints
- produces correct formats (JSON/YAML/Java/SQL)
- follows security and style requirements
- provides output that can be validated automatically

## What is Vibe Coding?
Vibe coding is rapid, iterative development where:
- the developer “steers” the code generation with short interactions
- the AI proposes a baseline implementation quickly
- the developer refines through tests, errors, and clarifying constraints

### Vibe coding loop (Mermaid)

```mermaid
flowchart TD
  A[Idea / User story] --> B[Write prompt (scope + constraints)]
  B --> C[AI generates code/config]
  C --> D[Run tests / lint / basic validation]
  D --> E{Pass?}
  E -- No --> F[Send failure logs + targeted prompt]
  F --> C
  E -- Yes --> G[Refine docs + security notes]
```

