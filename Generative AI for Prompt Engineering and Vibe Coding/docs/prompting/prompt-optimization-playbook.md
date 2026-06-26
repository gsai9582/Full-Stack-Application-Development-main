# Prompt Optimization Playbook

## Goal
Improve quality, efficiency, and maintainability of AI-generated outputs.

## 1) Baseline prompt (generic)
Generate with a simple instruction and minimal constraints.

**Typical issues:** inconsistent formatting, missing edge cases, weak security, incomplete validation.

## 2) Add structured constraints
Add:
- input/output schema requirements
- security constraints (auth, input validation, least privilege)
- coding conventions

## 3) Add validation instructions
Tell the model to:
- include unit tests
- handle errors
- produce minimal diffs and clear comments

## 4) Add few-shot examples
Provide sample endpoints or example YAML/Terraform blocks.

## 5) Compare outputs via evaluation rubric
Score:
- correctness
- security
- scalability
- maintainability
- efficiency

Use the evaluator in `tools/`.

---

## Mermaid: prompt optimization loop

```mermaid
flowchart LR
  A[Generic prompt] --> B[Generate output]
  B --> C[Validate]
  C --> D[Score with rubric]
  D --> E[Refine prompt]
  E --> B
```

