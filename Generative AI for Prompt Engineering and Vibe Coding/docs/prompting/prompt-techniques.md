# Prompt Engineering Techniques

## Zero-shot prompting
Give instructions without examples.

**Use when:** tasks are straightforward and the required output format is clear.

## Few-shot prompting
Provide 1–3 examples (input → desired output) to anchor style and format.

**Use when:** you need consistent structure (e.g., REST API JSON schema, YAML layout, Terraform module conventions).

## Role prompting
Ask the model to adopt a role (e.g., “You are a senior backend engineer focused on security”).

**Use when:** you want guardrails and best practices.

## Context-aware prompting
Provide relevant constraints and project context:
- expected endpoints
- data model
- security requirements
- runtime/platform constraints

**Use when:** output must integrate with existing systems.

## Chain-of-thought prompting (careful)
Some workflows request step-by-step reasoning. For real systems, prefer:
- “brief rationale”
- “decision summary”
- “checklist before final answer”

This reduces risk of verbose or incorrect reasoning while still improving correctness.

## Prompt refinement
A refinement loop:
- generate draft
- validate
- re-prompt with only the missing pieces

### Prompt refinement example
- Draft: generates an API but misses auth
- Feedback: “Add JWT auth and enforce RBAC; update tests accordingly”

## Output format discipline
Always instruct:
- exact file names
- exact schema (JSON/YAML)
- include tests
- include error handling

---

## Prompt template skeleton

```text
You are a {ROLE}.
Task: {TASK}.
Constraints:
- {CONSTRAINT_1}
- {CONSTRAINT_2}
Output format:
- Provide {REQUIRED_FORMAT}
Validation:
- Include {CHECKS}
```

